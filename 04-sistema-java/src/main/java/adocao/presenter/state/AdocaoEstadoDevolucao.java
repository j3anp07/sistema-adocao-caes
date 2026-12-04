package adocao.presenter.state;

import adocao.exception.NegocioException;
import adocao.model.Adocao;
import adocao.model.Devolucao;
import adocao.presenter.AdocaoPresenter;

import javax.swing.JOptionPane;

public class AdocaoEstadoDevolucao implements EstadoFormularioPresenter {

    private final AdocaoPresenter presenter;
    private final Adocao adocaoSelecionada;

    public AdocaoEstadoDevolucao(AdocaoPresenter presenter, Adocao adocaoSelecionada) {
        this.presenter = presenter;
        this.adocaoSelecionada = adocaoSelecionada;
    }

    @Override
    public void configurarControles() {
        presenter.setCamposAdocaoHabilitados(false);
        presenter.setCamposDevolucaoHabilitados(true);
        presenter.getView().getTxtMotivoDevolucao().requestFocus();

        presenter.setBotoesHabilitados(false, true, false, false, true);
    }

    @Override
    public void salvar() {
        try {
            Devolucao devolucao = presenter.montarDevolucaoDoFormulario(adocaoSelecionada);
            presenter.getAdocaoService().registrarDevolucao(devolucao);
            JOptionPane.showMessageDialog(presenter.getView(), "Devolução registrada com sucesso! O cão voltou a ficar disponível.", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            presenter.carregarTabela();
            presenter.setEstado(new AdocaoEstadoInicial(presenter));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(presenter.getView(), ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(presenter.getView(), "Erro inesperado ao registrar devolução: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void cancelar() {
        presenter.setEstado(new AdocaoEstadoVisualizacao(presenter, adocaoSelecionada));
    }
}