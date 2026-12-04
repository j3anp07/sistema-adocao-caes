package adocao.presenter.state;


import adocao.model.Cao;
import adocao.presenter.CaoPresenter;
import adocao.presenter.state.EstadoFormularioPresenter;

public class CaoEstadoVisualizacao implements EstadoFormularioPresenter {

    private final CaoPresenter presenter;
    private final Cao caoSelecionado;

    public CaoEstadoVisualizacao(CaoPresenter presenter, Cao caoSelecionado) {
        this.presenter = presenter;
        this.caoSelecionado = caoSelecionado;
    }

    @Override
    public void configurarControles() {
        presenter.preencherFormulario(caoSelecionado);
        presenter.setCamposHabilitados(false);
        // novo=true, salvar=false, editar=true, inativar=true, cancelar=true, limpar=false
        presenter.setBotoesHabilitados(true, false, true, true, true, false);
    }

    @Override
    public void salvar() {
        // Não salva em modo visualização
    }

    @Override
    public void cancelar() {
        presenter.setEstado(new CaoEstadoInicial(presenter));
    }
}