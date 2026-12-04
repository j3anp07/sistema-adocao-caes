package adocao.observer;

import adocao.dao.RegistroAlteracoesDAO;
import adocao.model.RegistroAlteracoes;

import java.time.LocalDateTime;

public class AuditoriaObserver implements EventoSistemaObserver {

    private final RegistroAlteracoesDAO registroAlteracoesDAO;
    private Integer idFuncionarioLogado;

    public AuditoriaObserver(RegistroAlteracoesDAO registroAlteracoesDAO) {
        this.registroAlteracoesDAO = registroAlteracoesDAO;
    }

    public void setIdFuncionarioLogado(Integer idFuncionarioLogado) {
        this.idFuncionarioLogado = idFuncionarioLogado;
    }

    @Override
    public void aoAlterarDados(String entidade, int idRegistro, String acao) {
        RegistroAlteracoes log = new RegistroAlteracoes();
        log.setIdFuncionario(idFuncionarioLogado);
        log.setDataAlteracao(LocalDateTime.now());
        log.setTabelaAlterada(entidade);
        log.setIdRegistro(idRegistro);
        log.setCampoAlterado("status / registro");
        log.setValorAnterior("-");
        log.setValorNovo(acao);
        log.setMotivo("Operação registrada via sistema");

        registroAlteracoesDAO.salvar(log);
    }
}