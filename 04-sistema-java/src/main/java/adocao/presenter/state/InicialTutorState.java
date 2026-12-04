package adocao.presenter.state;


import adocao.presenter.TutorPresenter;

public class InicialTutorState extends TutorState {

    public InicialTutorState(TutorPresenter presenter) {
        super(presenter);
    }

    @Override
    protected void configurarTela() {
        presenter.habilitarCamposCadastro(false);
        presenter.habilitarCamposAvaliacao(false);

        presenter.getView().getBtnNovo().setEnabled(true);
        presenter.getView().getBtnSalvar().setEnabled(false);
        presenter.getView().getBtnEditar().setEnabled(false);
        presenter.getView().getBtnAvaliar().setEnabled(false);
        presenter.getView().getBtnInativar().setEnabled(false);
        presenter.getView().getBtnCancelar().setEnabled(false);
    }
}