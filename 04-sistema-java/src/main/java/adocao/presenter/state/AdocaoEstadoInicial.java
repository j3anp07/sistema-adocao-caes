package adocao.presenter.state;


import adocao.presenter.AdocaoPresenter;
import adocao.presenter.state.EstadoFormularioPresenter;

public class AdocaoEstadoInicial implements EstadoFormularioPresenter {

    private final AdocaoPresenter presenter;

    public AdocaoEstadoInicial(AdocaoPresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void configurarControles() {
        presenter.limparFormulario();
        presenter.setCamposAdocaoHabilitados(false);
        presenter.setCamposDevolucaoHabilitados(false);
        // novaAdocao=true, salvar=false, concluirAdocao=false, registrarDevolucao=false, cancelar=false
        presenter.setBotoesHabilitados(true, false, false, false, false);
    }

    @Override
    public void salvar() {
        // Nenhuma ação no estado inicial
    }

    @Override
    public void cancelar() {
        configurarControles();
    }
}