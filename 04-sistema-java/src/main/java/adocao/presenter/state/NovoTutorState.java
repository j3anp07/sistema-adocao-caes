package adocao.presenter.state;


import adocao.presenter.TutorPresenter;

public class NovoTutorState extends TutorState {

    public NovoTutorState(TutorPresenter presenter) {
        super(presenter);
    }

    @Override
    protected void configurarTela() {
        presenter.habilitarCamposCadastro(true);
        presenter.habilitarCamposAvaliacao(false);
        presenter.getView().getCbStatus().setEnabled(false); // Inicia como Pendente

        presenter.getView().getBtnNovo().setEnabled(false);
        presenter.getView().getBtnSalvar().setEnabled(true);
        presenter.getView().getBtnEditar().setEnabled(false);
        presenter.getView().getBtnAvaliar().setEnabled(false);
        presenter.getView().getBtnInativar().setEnabled(false);
        presenter.getView().getBtnCancelar().setEnabled(true);
    }

    @Override
    public void salvar() {
        presenter.executarCadastro();
    }
}