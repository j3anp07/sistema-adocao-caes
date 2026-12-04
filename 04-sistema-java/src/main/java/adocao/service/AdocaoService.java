package adocao.service;

import adocao.dao.AdocaoDAO;
import adocao.dao.CaoDAO;
import adocao.dao.DevolucaoDAO;
import adocao.dao.TutorDAO;
import adocao.exception.NegocioException;
import adocao.model.Adocao;
import adocao.model.Cao;
import adocao.model.Devolucao;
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

    private final List<RegraElegibilidadeAdocao> regrasElegibilidade;
    private final List<EventoSistemaObserver> observers;

    public AdocaoService(AdocaoDAO adocaoDAO,
                         CaoDAO caoDAO,
                         TutorDAO tutorDAO,
                         DevolucaoDAO devolucaoDAO) {
        this.adocaoDAO = adocaoDAO;
        this.caoDAO = caoDAO;
        this.tutorDAO = tutorDAO;
        this.devolucaoDAO = devolucaoDAO;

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
        if (adocaoDAO.existeAdocaoAtivaParaCao(cao.getIdCao())) {
            throw new NegocioException("Já existe uma adoção ativa registrada para este cão.");
        }

        // Executa todas as Strategies de elegibilidade
        for (int i = 0; i < regrasElegibilidade.size(); i++) {
            regrasElegibilidade.get(i).validar(cao, tutor, adocao);
        }

        if (adocao.getDataAdocao() == null) {
            adocao.setDataAdocao(LocalDate.now());
        }
        if (adocao.getTermoAssinado() == null || adocao.getTermoAssinado().trim().isEmpty()) {
            adocao.setTermoAssinado("N");
        }
        if (adocao.getSituacao() == null || adocao.getSituacao().trim().isEmpty()) {
            adocao.setSituacao("Concluída");
        }

        // Aplica transição via padrão State
        EstadoAdocaoCao estadoAtual = EstadoAdocaoFactory.obterEstado(cao);
        if ("Concluída".equalsIgnoreCase(adocao.getSituacao())) {
            estadoAtual.concluirAdocao(cao);
        } else {
            estadoAtual.iniciarProcesso(cao);
        }

        Adocao salva = adocaoDAO.salvar(adocao);
        caoDAO.atualizar(cao);

        notificarObservers("adocao", salva.getIdAdocao(), "Adoção registrada (" + salva.getSituacao() + ")");

        return salva;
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