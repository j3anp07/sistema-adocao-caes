package adocao.presenter.state;


import adocao.presenter.TutorPresenter;

public abstract class TutorState {

    protected final TutorPresenter presenter;

    public TutorState(TutorPresenter presenter) {
        this.presenter = presenter;
        configurarTela();
    }

    protected abstract void configurarTela();

    public void novo() {
        presenter.limparCampos();
        presenter.setState(new NovoTutorState(presenter));
    }

    public void salvar() {
        throw new IllegalStateException("Operação 'Salvar' não permitida no estado atual.");
    }

    public void editar() {
        throw new IllegalStateException("Operação 'Editar' não permitida no estado atual.");
    }

    public void avaliar() {
        throw new IllegalStateException("Operação 'Registrar Avaliação' não permitida no estado atual.");
    }

    public void inativar() {
        throw new IllegalStateException("Operação 'Inativar' não permitida no estado atual.");
    }

    public void cancelar() {
        presenter.limparCampos();
        presenter.setState(new InicialTutorState(presenter));
    }
}