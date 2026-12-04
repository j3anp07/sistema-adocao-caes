package adocao.presenter;


import adocao.exception.NegocioException;
import adocao.model.Cao;
import adocao.observer.EventoSistemaObserver;
import adocao.presenter.state.CaoEstadoEdicao;
import adocao.presenter.state.CaoEstadoInclusao;
import adocao.presenter.state.CaoEstadoInicial;
import adocao.presenter.state.CaoEstadoVisualizacao;
import adocao.presenter.state.EstadoFormularioPresenter;
import adocao.service.CaoService;
import adocao.view.CaoView;

import javax.swing.JOptionPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class CaoPresenter implements EventoSistemaObserver {

    private final CaoView view;
    private final CaoService caoService;
    private EstadoFormularioPresenter estadoAtual;
    private List<Cao> listaAtualCaes;
    private Cao caoSelecionado;

    public CaoPresenter(CaoView view, CaoService caoService) {
        this.view = view;
        this.caoService = caoService;
        this.listaAtualCaes = new ArrayList<Cao>();

        this.view.setLocationRelativeTo(null);
        configurarEventos();
        setEstado(new CaoEstadoInicial(this));
        carregarTabela();
    }

    public void setEstado(EstadoFormularioPresenter novoEstado) {
        this.estadoAtual = novoEstado;
        this.estadoAtual.configurarControles();
    }

    private void configurarEventos() {
        view.getBtnNovo().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                caoSelecionado = null;
                view.getTblCaes().clearSelection();
                setEstado(new CaoEstadoInclusao(CaoPresenter.this));
            }
        });

        view.getBtnSalvar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                estadoAtual.salvar();
            }
        });

        view.getBtnEditar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (caoSelecionado != null) {
                    setEstado(new CaoEstadoEdicao(CaoPresenter.this, caoSelecionado));
                }
            }
        });

        view.getBtnInativar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inativarCaoSelecionado();
            }
        });

        view.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                caoSelecionado = null;
                view.getTblCaes().clearSelection();
                estadoAtual.cancelar();
            }
        });

        view.getBtnLimpar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limparFormulario();
            }
        });

        view.getBtnPesquisar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String termo = view.getTxtPesquisar().getText();
                atualizarTabela(caoService.pesquisar(termo));
            }
        });

        view.getTblCaes().getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    int linha = view.getTblCaes().getSelectedRow();
                    if (linha >= 0 && linha < listaAtualCaes.size()) {
                        caoSelecionado = listaAtualCaes.get(linha);
                        setEstado(new CaoEstadoVisualizacao(CaoPresenter.this, caoSelecionado));
                    }
                }
            }
        });
    }

    private void inativarCaoSelecionado() {
        if (caoSelecionado == null) {
            return;
        }
        String motivo = JOptionPane.showInputDialog(view, "Informe o motivo da inativação do cão:", "Inativar Cão", JOptionPane.QUESTION_MESSAGE);
        if (motivo == null) {
            return;
        }
        try {
            caoService.inativar(caoSelecionado.getIdCao(), motivo);
            JOptionPane.showMessageDialog(view, "Cão inativado com sucesso.", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            caoSelecionado = null;
            carregarTabela();
            setEstado(new CaoEstadoInicial(this));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(view, ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }

    public void carregarTabela() {
        atualizarTabela(caoService.listarTodos());
    }

    private void atualizarTabela(List<Cao> caes) {
        this.listaAtualCaes = caes;
        DefaultTableModel model = (DefaultTableModel) view.getTblCaes().getModel();
        model.setRowCount(0);

        for (int i = 0; i < caes.size(); i++) {
            Cao c = caes.get(i);
            model.addRow(new Object[]{
                c.getIdCao(),
                c.getNome(),
                c.getRaca(),
                c.getSexo(),
                c.getIdade(),
                c.getPorte(),
                c.getStatusAdocao(),
                c.getAtivo()
            });
        }
    }

    public Cao montarCaoDoFormulario() {
        Cao cao = new Cao();
        String idTexto = view.getTxtId().getText();
        if (idTexto != null && !idTexto.trim().isEmpty()) {
            cao.setIdCao(Integer.parseInt(idTexto.trim()));
        }

        cao.setNome(view.getTxtNome().getText());
        cao.setRaca(view.getTxtRaca().getText());
        cao.setSexo((String) view.getCbSexo().getSelectedItem());
        cao.setIdade((Integer) view.getSpnIdade().getValue());
        cao.setPorte((String) view.getCbPorte().getSelectedItem());

        String pesoTexto = view.getTxtPeso().getText();
        if (pesoTexto != null && !pesoTexto.trim().isEmpty()) {
            try {
                cao.setPeso(Double.parseDouble(pesoTexto.trim().replace(",", ".")));
            } catch (NumberFormatException ex) {
                throw new NegocioException("Peso inválido. Informe um valor numérico.");
            }
        }

        cao.setCastrado((String) view.getCbCadastrado().getSelectedItem());
        cao.setPelagemCor(view.getTxtPelagemCor().getText());
        cao.setOrigem(view.getTxtOrigem().getText());
        cao.setTemperamento(view.getTxtTemperamento().getText());
        cao.setStatusAdocao((String) view.getCbAdocao().getSelectedItem());
        cao.setCondicaoSaude(view.getTxtCondicaoSaude().getText());

        return cao;
    }

    public void preencherFormulario(Cao c) {
        view.getTxtId().setText(String.valueOf(c.getIdCao()));
        view.getTxtNome().setText(c.getNome());
        view.getTxtRaca().setText(c.getRaca());
        view.getCbSexo().setSelectedItem(c.getSexo());
        view.getSpnIdade().setValue(c.getIdade());
        view.getCbPorte().setSelectedItem(c.getPorte());
        if (c.getPeso() != null) {
            view.getTxtPeso().setText(String.valueOf(c.getPeso()));
        } else {
            view.getTxtPeso().setText("");
        }
        view.getCbCadastrado().setSelectedItem(c.getCastrado());
        view.getTxtPelagemCor().setText(c.getPelagemCor());
        view.getTxtOrigem().setText(c.getOrigem());
        view.getTxtTemperamento().setText(c.getTemperamento());
        view.getCbAdocao().setSelectedItem(c.getStatusAdocao());
        view.getTxtCondicaoSaude().setText(c.getCondicaoSaude());
    }

    public void limparFormulario() {
        view.getTxtId().setText("");
        view.getTxtNome().setText("");
        view.getTxtRaca().setText("");
        view.getCbSexo().setSelectedIndex(0);
        view.getSpnIdade().setValue(0);
        view.getCbPorte().setSelectedIndex(0);
        view.getTxtPeso().setText("");
        view.getCbCadastrado().setSelectedIndex(0);
        view.getTxtPelagemCor().setText("");
        view.getTxtOrigem().setText("");
        view.getTxtTemperamento().setText("");
        view.getCbAdocao().setSelectedIndex(0);
        view.getTxtCondicaoSaude().setText("");
    }

    public void setCamposHabilitados(boolean habilitado) {
        view.getTxtNome().setEnabled(habilitado);
        view.getTxtRaca().setEnabled(habilitado);
        view.getCbSexo().setEnabled(habilitado);
        view.getSpnIdade().setEnabled(habilitado);
        view.getCbPorte().setEnabled(habilitado);
        view.getTxtPeso().setEnabled(habilitado);
        view.getCbCadastrado().setEnabled(habilitado);
        view.getTxtPelagemCor().setEnabled(habilitado);
        view.getTxtOrigem().setEnabled(habilitado);
        view.getTxtTemperamento().setEnabled(habilitado);
        view.getCbAdocao().setEnabled(habilitado);
        view.getTxtCondicaoSaude().setEnabled(habilitado);
    }

    public void setBotoesHabilitados(boolean novo, boolean salvar, boolean editar, boolean inativar, boolean cancelar, boolean limpar) {
        view.getBtnNovo().setEnabled(novo);
        view.getBtnSalvar().setEnabled(salvar);
        view.getBtnEditar().setEnabled(editar);
        view.getBtnInativar().setEnabled(inativar);
        view.getBtnCancelar().setEnabled(cancelar);
        view.getBtnLimpar().setEnabled(limpar);
    }

    public CaoView getView() {
        return view;
    }

    public CaoService getCaoService() {
        return caoService;
    }

    @Override
    public void aoAlterarDados(String entidade, int idRegistro, String acao) {
        if ("adocao".equalsIgnoreCase(entidade) || "devolucao".equalsIgnoreCase(entidade)) {
            carregarTabela();
        }
    }
}