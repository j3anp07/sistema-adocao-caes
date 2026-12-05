package adocao.service;

import adocao.dao.AdocaoDAO;
import adocao.dao.CaoDAO;
import adocao.dao.DevolucaoDAO;
import adocao.dao.FuncionarioDAO;
import adocao.dao.TutorDAO;
import adocao.exception.NegocioException;
import adocao.model.Adocao;
import adocao.model.Cao;
import adocao.model.Devolucao;
import adocao.model.Funcionario;
import adocao.model.Tutor;
import adocao.observer.EventoSistemaObserver;
import adocao.state.EstadoAdocaoCao;
import adocao.state.EstadoAdocaoFactory;
import adocao.strategy.RegraAptidaoTutorStrategy;
import adocao.strategy.RegraCondicaoSaudeGerenteStrategy;
import adocao.strategy.RegraElegibilidadeAdocao;
import adocao.strategy.RegraPorteMoradiaStrategy;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AdocaoService {

    private final AdocaoDAO adocaoDAO;
    private final CaoDAO caoDAO;
    private final TutorDAO tutorDAO;
    private final DevolucaoDAO devolucaoDAO;
    private final FuncionarioDAO funcionarioDAO;

    private final List<RegraElegibilidadeAdocao> regrasElegibilidade;
    private final List<EventoSistemaObserver> observers;

    public AdocaoService(AdocaoDAO adocaoDAO,
                         CaoDAO caoDAO,
                         TutorDAO tutorDAO,
                         DevolucaoDAO devolucaoDAO,
                         FuncionarioDAO funcionarioDAO) {
        this.adocaoDAO = adocaoDAO;
        this.caoDAO = caoDAO;
        this.tutorDAO = tutorDAO;
        this.devolucaoDAO = devolucaoDAO;
        this.funcionarioDAO = funcionarioDAO;

        this.regrasElegibilidade = new ArrayList<RegraElegibilidadeAdocao>();
        this.regrasElegibilidade.add(new RegraAptidaoTutorStrategy());
        this.regrasElegibilidade.add(new RegraPorteMoradiaStrategy());
        this.regrasElegibilidade.add(new RegraCondicaoSaudeGerenteStrategy());

        this.observers = new ArrayList<EventoSistemaObserver>();
    }

    public void adicionarObserver(EventoSistemaObserver observer) {
        if (observer != null) {
            this.observers.add(observer);
        }
    }

    private void notificarObservers(String entidade, int idRegistro, String acao) {
        for (int i = 0; i < observers.size(); i++) {
            observers.get(i).aoAlterarDados(entidade, idRegistro, acao);
        }
    }

    public Adocao registrarAdocao(Adocao adocao) {
        if (adocao == null) {
            throw new NegocioException("Os dados da adoção devem ser informados.");
        }
        if (adocao.getIdCao() <= 0 || adocao.getIdTutor() <= 0 || adocao.getIdFuncionario() <= 0) {
            throw new NegocioException("Cão, tutor e funcionário responsável são obrigatórios.");
        }

        Cao cao = caoDAO.buscarPorId(adocao.getIdCao());
        if (cao == null) {
            throw new NegocioException("Cão não encontrado.");
        }

        Tutor tutor = tutorDAO.buscarPorId(adocao.getIdTutor());
        if (tutor == null) {
            throw new NegocioException("Tutor não encontrado.");
        }

        if (!"S".equalsIgnoreCase(cao.getAtivo())) {
            throw new NegocioException("Este cão está inativo no sistema.");
        }

        // Garante autorização automática caso o funcionário responsável seja Gerente
        if (adocao.getIdGerenteAutorizacao() == null && funcionarioDAO != null) {
            Funcionario funcResponsavel = funcionarioDAO.buscarPorId(adocao.getIdFuncionario());
            if (funcResponsavel != null && "Gerente".equalsIgnoreCase(funcResponsavel.getCargo())) {
                adocao.setIdGerenteAutorizacao(funcResponsavel.getIdFuncionario());
            }
        }

        boolean isNovaAdocao = (adocao.getIdAdocao() <= 0);

        // RN8: Só bloqueia se for uma NOVA adoção para um cão que já possui processo/adoção ativa
        if (isNovaAdocao && adocaoDAO.existeAdocaoAtivaParaCao(cao.getIdCao())) {
            throw new NegocioException("Já existe uma adoção ativa ou em andamento registrada para este cão.");
        }

        // Executa todas as Strategies de elegibilidade (exceto quando estiver apenas cancelando)
        if (!"Cancelada".equalsIgnoreCase(adocao.getSituacao())) {
            for (int i = 0; i < regrasElegibilidade.size(); i++) {
                regrasElegibilidade.get(i).validar(cao, tutor, adocao);
            }
        }

        if (adocao.getSituacao() == null || adocao.getSituacao().trim().isEmpty()) {
            adocao.setSituacao("Em Andamento");
        }

        // RN11: Obriga concordar com o Termo de Responsabilidade
        if (!"Cancelada".equalsIgnoreCase(adocao.getSituacao())
                && !"S".equalsIgnoreCase(adocao.getTermoAssinado())) {
            throw new NegocioException("É obrigatório marcar a concordância com o Termo de Responsabilidade (RN11).");
        }

        if ("Em Andamento".equalsIgnoreCase(adocao.getSituacao())) {
            if (adocao.getDataAssinatura() == null) {
                adocao.setDataAssinatura(LocalDate.now());
            }
            adocao.setDataAdocao(null);
            cao.setStatusAdocao("Em processo");
        } else if ("Concluída".equalsIgnoreCase(adocao.getSituacao())) {
            if (adocao.getDataAssinatura() == null) {
                adocao.setDataAssinatura(LocalDate.now());
            }
            adocao.setDataAdocao(LocalDate.now());
            cao.setStatusAdocao("Adotado");
        } else if ("Cancelada".equalsIgnoreCase(adocao.getSituacao())) {
            cao.setStatusAdocao("Disponível");
        }

        if (isNovaAdocao) {
            adocao = adocaoDAO.salvar(adocao);
        } else {
            adocaoDAO.atualizar(adocao);
        }

        caoDAO.atualizar(cao);
        notificarObservers("adocao", adocao.getIdAdocao(), "Adoção #" + adocao.getIdAdocao() + " -> " + adocao.getSituacao());

        return adocao;
    }

    public Devolucao registrarDevolucao(Devolucao devolucao) {
        if (devolucao == null) {
            throw new NegocioException("Os dados da devolução devem ser informados.");
        }
        if (devolucao.getIdAdocao() <= 0 || devolucao.getIdFuncionario() <= 0) {
            throw new NegocioException("A adoção e o funcionário responsável são obrigatórios.");
        }
        if (devolucao.getMotivo() == null || devolucao.getMotivo().trim().isEmpty()) {
            throw new NegocioException("O motivo da devolução é obrigatório.");
        }

        Adocao adocao = adocaoDAO.buscarPorId(devolucao.getIdAdocao());
        if (adocao == null) {
            throw new NegocioException("Registro de adoção não encontrado.");
        }
        if ("Devolvida".equalsIgnoreCase(adocao.getSituacao())) {
            throw new NegocioException("Esta adoção já foi devolvida anteriormente.");
        }

        if (devolucao.getDataDevolucao() == null) {
            devolucao.setDataDevolucao(LocalDate.now());
        }

        Devolucao salva = devolucaoDAO.salvar(devolucao);

        adocao.setSituacao("Devolvida");
        adocaoDAO.atualizar(adocao);

        Cao cao = caoDAO.buscarPorId(adocao.getIdCao());
        if (cao != null) {
            // Aplica devolução via padrão State
            EstadoAdocaoCao estadoAtual = EstadoAdocaoFactory.obterEstado(cao);
            estadoAtual.devolver(cao);

            if (devolucao.getCondicaoSaude() != null && !devolucao.getCondicaoSaude().trim().isEmpty()) {
                cao.setCondicaoSaude(devolucao.getCondicaoSaude().trim());
            }
            caoDAO.atualizar(cao);
        }

        notificarObservers("devolucao", salva.getIdDevolucao(), "Devolução registrada para adoção #" + adocao.getIdAdocao());

        return salva;
    }

    public List<Adocao> listarTodas() {
        return adocaoDAO.listarTodos();
    }

    public List<Devolucao> listarDevolucoesPorAdocao(int idAdocao) {
        return devolucaoDAO.listarPorAdocao(idAdocao);
    }
}