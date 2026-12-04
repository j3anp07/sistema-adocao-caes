package adocao.presenter;


import adocao.dao.FuncionarioDAO;
import adocao.dao.PessoaDAO;
import adocao.dao.RegistroAlteracoesDAO;
import adocao.model.Funcionario;
import adocao.model.Pessoa;
import adocao.model.RegistroAlteracoes;
import adocao.view.AuditoriaView;

import javax.swing.table.DefaultTableModel;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class AuditoriaPresenter {

    private final AuditoriaView view;
    private final RegistroAlteracoesDAO registroAlteracoesDAO;
    private final FuncionarioDAO funcionarioDAO;
    private final PessoaDAO pessoaDAO;

    private List<RegistroAlteracoes> listaAtual = new ArrayList<>();
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public AuditoriaPresenter(AuditoriaView view,
                              RegistroAlteracoesDAO registroAlteracoesDAO,
                              FuncionarioDAO funcionarioDAO,
                              PessoaDAO pessoaDAO) {
        this.view = view;
        this.registroAlteracoesDAO = registroAlteracoesDAO;
        this.funcionarioDAO = funcionarioDAO;
        this.pessoaDAO = pessoaDAO;

        configurarEventos();
        carregarTabela();
    }

    private void configurarEventos() {
        view.getBtnPesquisar().addActionListener(e -> filtrar());
        view.getBtnAtualizar().addActionListener(e -> {
            view.getCbEntidade().setSelectedIndex(0);
            view.getTxtPesquisar().setText("");
            carregarTabela();
        });
        view.getBtnFechar().addActionListener(e -> view.dispose());

        view.getTblAuditoria().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int linha = view.getTblAuditoria().getSelectedRow();
                if (linha >= 0 && linha < listaAtual.size()) {
                    exibirDetalhes(listaAtual.get(linha));
                }
            }
        });
    }

    private void carregarTabela() {
        atualizarTabela(registroAlteracoesDAO.listarTodos());
    }

    private void filtrar() {
        String entidadeFiltro = (String) view.getCbEntidade().getSelectedItem();
        String texto = view.getTxtPesquisar().getText().trim().toLowerCase();

        List<RegistroAlteracoes> todas = registroAlteracoesDAO.listarTodos();
        List<RegistroAlteracoes> filtradas = new ArrayList<>();

        for (RegistroAlteracoes r : todas) {
            boolean matchEntidade = "Todas".equalsIgnoreCase(entidadeFiltro)
                    || (r.getTabelaAlterada() != null && r.getTabelaAlterada().toLowerCase().contains(normalizarEntidade(entidadeFiltro)));

            String func = obterNomeFuncionario(r.getIdFuncionario()).toLowerCase();
            String acao = r.getValorNovo() != null ? r.getValorNovo().toLowerCase() : "";
            String idReg = String.valueOf(r.getIdRegistro());

            boolean matchTexto = texto.isEmpty() || func.contains(texto) || acao.contains(texto) || idReg.contains(texto);

            if (matchEntidade && matchTexto) {
                filtradas.add(r);
            }
        }
        atualizarTabela(filtradas);
    }

    private String normalizarEntidade(String combo) {
        switch (combo) {
            case "Cão": return "cao";
            case "Tutor": return "tutor";
            case "Adoção": return "adocao";
            case "Devolução": return "devolucao";
            case "Registro Médico": return "medico";
            case "Funcionário": return "funcionario";
            default: return combo.toLowerCase();
        }
    }

    private void atualizarTabela(List<RegistroAlteracoes> lista) {
        this.listaAtual = lista;
        DefaultTableModel model = (DefaultTableModel) view.getTblAuditoria().getModel();
        model.setRowCount(0);
        for (RegistroAlteracoes r : lista) {
            String dataHora = r.getDataAlteracao() != null ? r.getDataAlteracao().format(formatter) : "-";
            model.addRow(new Object[]{
                r.getIdAlteracao(),
                dataHora,
                r.getTabelaAlterada(),
                r.getIdRegistro(),
                r.getValorNovo(),
                obterNomeFuncionario(r.getIdFuncionario())
            });
        }
    }

    private void exibirDetalhes(RegistroAlteracoes r) {
        StringBuilder sb = new StringBuilder();
        sb.append("ID Log: ").append(r.getIdAlteracao()).append("\n");
        sb.append("Data/Hora: ").append(r.getDataAlteracao() != null ? r.getDataAlteracao().format(formatter) : "-").append("\n");
        sb.append("Responsável: ").append(obterNomeFuncionario(r.getIdFuncionario())).append("\n");
        sb.append("Tabela / Registro: ").append(r.getTabelaAlterada()).append(" #").append(r.getIdRegistro()).append("\n");
        sb.append("Campo Alterado: ").append(r.getCampoAlterado()).append("\n");
        sb.append("Valor Anterior: ").append(r.getValorAnterior()).append("\n");
        sb.append("Valor Novo: ").append(r.getValorNovo()).append("\n");
        sb.append("Motivo: ").append(r.getMotivo());
        view.getTxtDetalhes().setText(sb.toString());
    }

    private String obterNomeFuncionario(Integer idFunc) {
        if (idFunc == null) return "SISTEMA";
        Funcionario f = funcionarioDAO.buscarPorId(idFunc);
        if (f != null) {
            Pessoa p = pessoaDAO.buscarPorId(f.getIdPessoa());
            if (p != null) return p.getNome();
        }
        return "Func. #" + idFunc;
    }
}