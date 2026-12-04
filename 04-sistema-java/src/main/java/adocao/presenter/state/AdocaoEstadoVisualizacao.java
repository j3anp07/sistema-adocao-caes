package adocao.presenter.state;

import adocao.model.Adocao;
import adocao.presenter.AdocaoPresenter;

public class AdocaoEstadoVisualizacao implements EstadoFormularioPresenter {

    private final AdocaoPresenter presenter;
    private final Adocao adocaoSelecionada;

    public AdocaoEstadoVisualizacao(AdocaoPresenter presenter, Adocao adocaoSelecionada) {
        this.presenter = presenter;
        this.adocaoSelecionada = adocaoSelecionada;
    }

    @Override
    public void configurarControles() {
        presenter.preencherFormulario(adocaoSelecionada);
        presenter.setCamposAdocaoHabilitados(false);
        presenter.setCamposDevolucaoHabilitados(false);
        boolean emAndamento = "Em Andamento".equalsIgnoreCase(adocaoSelecionada.getSituacao());
        boolean concluida = "Concluída".equalsIgnoreCase(adocaoSelecionada.getSituacao()) || "Ativa".equalsIgnoreCase(adocaoSelecionada.getSituacao());
        presenter.getView().getCbStatus().setEnabled(emAndamento);
        presenter.setBotoesHabilitados(true, emAndamento, emAndamento, concluida, true);
    }

    @Override
    public void salvar() {
    }

    @Override
    public void cancelar() {
        presenter.setEstado(new AdocaoEstadoInicial(presenter));
    }
}