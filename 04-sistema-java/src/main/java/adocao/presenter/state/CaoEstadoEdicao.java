package adocao.presenter.state;


import adocao.exception.NegocioException;
import adocao.model.Cao;
import adocao.presenter.CaoPresenter;
import adocao.presenter.state.EstadoFormularioPresenter;

import javax.swing.JOptionPane;

public class CaoEstadoEdicao implements EstadoFormularioPresenter {

    private final CaoPresenter presenter;
    private final Cao caoOriginal;

    public CaoEstadoEdicao(CaoPresenter presenter, Cao caoOriginal) {
        this.presenter = presenter;
        this.caoOriginal = caoOriginal;
    }

    @Override
    public void configurarControles() {
        presenter.setCamposHabilitados(true);
        // novo=false, salvar=true, editar=false, inativar=false, cancelar=true, limpar=false
        presenter.setBotoesHabilitados(false, true, false, false, true, false);
    }

    @Override
    public void salvar() {
        try {
            Cao caoEditado = presenter.montarCaoDoFormulario();
            caoEditado.setIdCao(caoOriginal.getIdCao());
            caoEditado.setDataEntrada(caoOriginal.getDataEntrada());
            caoEditado.setAtivo(caoOriginal.getAtivo());

            presenter.getCaoService().atualizar(caoEditado);
            JOptionPane.showMessageDialog(presenter.getView(), "Dados do cão atualizados com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            presenter.carregarTabela();
            presenter.setEstado(new CaoEstadoInicial(presenter));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(presenter.getView(), ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(presenter.getView(), "Erro inesperado ao atualizar cão: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void cancelar() {
        presenter.setEstado(new CaoEstadoVisualizacao(presenter, caoOriginal));
    }
}