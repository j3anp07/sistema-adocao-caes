package adocao.presenter.state;

import adocao.exception.NegocioException;
import adocao.model.Adocao;
import adocao.presenter.AdocaoPresenter;

import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class AdocaoEstadoInclusao implements EstadoFormularioPresenter {

    private final AdocaoPresenter presenter;

    public AdocaoEstadoInclusao(AdocaoPresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void configurarControles() {
presenter.limparFormulario();
presenter.carregarCombosDisponiveis();
presenter.setCamposAdocaoHabilitados(true);
presenter.setCamposDevolucaoHabilitados(false);
presenter.getView().getTxtDataInicio().setText(java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
presenter.getView().getTxtDataInicio().setEditable(false);
presenter.getView().getTxtDataAdocao().setEditable(false);
presenter.getView().getCbStatus().setSelectedItem("Em Andamento");
presenter.getView().getCbStatus().setEnabled(false); // Status inicial imutável
presenter.setBotoesHabilitados(false, true, false, false, true);
    }

    @Override
    public void salvar() {
        try {
            Adocao novaAdocao = presenter.montarAdocaoDoFormulario();
            presenter.getAdocaoService().registrarAdocao(novaAdocao);
            JOptionPane.showMessageDialog(presenter.getView(), "Adoção registrada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            presenter.carregarTabela();
            presenter.setEstado(new AdocaoEstadoInicial(presenter));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(presenter.getView(), ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(presenter.getView(), "Erro inesperado ao registrar adoção: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void cancelar() {
        presenter.setEstado(new AdocaoEstadoInicial(presenter));
    }
}