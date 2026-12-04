package adocao.presenter.state;


import adocao.presenter.TutorPresenter;

public class VisualizarTutorState extends TutorState {

    public VisualizarTutorState(TutorPresenter presenter) {
        super(presenter);
    }

    @Override
    protected void configurarTela() {
        presenter.habilitarCamposCadastro(false);
        presenter.habilitarCamposAvaliacao(true); // Permite preencher parecer e resultado

        presenter.getView().getBtnNovo().setEnabled(true);
        presenter.getView().getBtnSalvar().setEnabled(false);
        presenter.getView().getBtnEditar().setEnabled(true);
        presenter.getView().getBtnAvaliar().setEnabled(true);
        presenter.getView().getBtnInativar().setEnabled(true);
        presenter.getView().getBtnCancelar().setEnabled(true);
    }

    @Override
    public void editar() {
        presenter.setState(new EditarTutorState(presenter));
    }

    @Override
    public void avaliar() {
        presenter.executarAvaliacao();
    }

    @Override
    public void inativar() {
        presenter.executarInativacao();
    }
}