package adocao.presenter.state;


import adocao.presenter.CaoPresenter;
import adocao.presenter.state.EstadoFormularioPresenter;

public class CaoEstadoInicial implements EstadoFormularioPresenter {

    private final CaoPresenter presenter;

    public CaoEstadoInicial(CaoPresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void configurarControles() {
        presenter.limparFormulario();
        presenter.setCamposHabilitados(false);
        // novo=true, salvar=false, editar=false, inativar=false, cancelar=false, limpar=false
        presenter.setBotoesHabilitados(true, false, false, false, false, false);
    }

    @Override
    public void salvar() {
        // Não executa ação no estado inicial
    }

    @Override
    public void cancelar() {
        configurarControles();
    }
}