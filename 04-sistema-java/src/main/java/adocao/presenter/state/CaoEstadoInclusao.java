package adocao.presenter.state;


import adocao.exception.NegocioException;
import adocao.model.Cao;
import adocao.presenter.CaoPresenter;
import adocao.presenter.state.EstadoFormularioPresenter;

import javax.swing.JOptionPane;

public class CaoEstadoInclusao implements EstadoFormularioPresenter {

    private final CaoPresenter presenter;

    public CaoEstadoInclusao(CaoPresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void configurarControles() {
        presenter.limparFormulario();
        presenter.setCamposHabilitados(true);
        // novo=false, salvar=true, editar=false, inativar=false, cancelar=true, limpar=true
        presenter.setBotoesHabilitados(false, true, false, false, true, true);
    }

    @Override
    public void salvar() {
        try {
            Cao novoCao = presenter.montarCaoDoFormulario();
            presenter.getCaoService().cadastrar(novoCao);
            JOptionPane.showMessageDialog(presenter.getView(), "Cão cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            presenter.carregarTabela();
            presenter.setEstado(new CaoEstadoInicial(presenter));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(presenter.getView(), ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(presenter.getView(), "Erro inesperado ao cadastrar cão: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void cancelar() {
        presenter.setEstado(new CaoEstadoInicial(presenter));
    }
}