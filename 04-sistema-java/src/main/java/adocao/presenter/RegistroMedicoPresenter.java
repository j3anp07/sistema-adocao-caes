package adocao.presenter;


import adocao.dao.FuncionarioDAO;
import adocao.dao.PessoaDAO;
import adocao.dao.RegistroMedicoDAO;
import adocao.exception.NegocioException;
import adocao.model.Cao;
import adocao.model.ContaAcesso;
import adocao.model.Funcionario;
import adocao.model.Pessoa;
import adocao.model.RegistroMedico;
import adocao.service.CaoService;
import adocao.service.RegistroMedicoService;
import adocao.view.RegistroMedicoView;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class RegistroMedicoPresenter {

    private final RegistroMedicoView view;
    private final RegistroMedicoService registroMedicoService;
    private final RegistroMedicoDAO registroMedicoDAO;
    private final CaoService caoService;
    private final FuncionarioDAO funcionarioDAO;
    private final PessoaDAO pessoaDAO;
    private final ContaAcesso contaLogada;

    private List<RegistroMedico> listaAtual = new ArrayList<>();
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private final boolean podeEditarClinico;

    public RegistroMedicoPresenter(RegistroMedicoView view,
                                   RegistroMedicoService registroMedicoService,
                                   RegistroMedicoDAO registroMedicoDAO,
                                   CaoService caoService,
                                   FuncionarioDAO funcionarioDAO,
                                   PessoaDAO pessoaDAO,
                                   ContaAcesso contaLogada) {
        this.view = view;
        this.registroMedicoService = registroMedicoService;
        this.registroMedicoDAO = registroMedicoDAO;
        this.caoService = caoService;
        this.funcionarioDAO = funcionarioDAO;
        this.pessoaDAO = pessoaDAO;
        this.contaLogada = contaLogada;
        this.podeEditarClinico = verificarPermissaoClinica();

        configurarEventos();
        carregarCaes();
        carregarTabela();
        configurarEstadoInicial();
    }

    private boolean verificarPermissaoClinica() {
        if (contaLogada == null) return false;
        Funcionario f = funcionarioDAO.buscarPorId(contaLogada.getIdFuncionario());
        if (f == null || f.getCargo() == null) return false;
        String cargo = f.getCargo().toLowerCase();
        // RNF4.4: Apenas Veterinário ou superior (Gerente/Administrador) pode registrar
        return cargo.contains("veterin") || cargo.contains("gerente") || cargo.contains("admin");
    }

    private void configurarEstadoInicial() {
        limparCampos();
        setCamposHabilitados(false);
        // RNF4.1: Registros clínicos são imutáveis após salvos (botão Editar desabilitado)
        view.getBtnEditar().setEnabled(false);
        view.getBtnSalvar().setEnabled(false);
        view.getBtnCancelar().setEnabled(false);
        view.getBtnNovo().setEnabled(podeEditarClinico);
    }

    private void configurarEventos() {
        view.getBtnNovo().addActionListener(e -> {
            limparCampos();
            setCamposHabilitados(true);
            view.getTxtDataAtendimento().setText(LocalDate.now().format(formatter));
            preencherVeterinarioLogado();
            view.getBtnNovo().setEnabled(false);
            view.getBtnSalvar().setEnabled(true);
            view.getBtnCancelar().setEnabled(true);
        });

        view.getBtnSalvar().addActionListener(e -> salvar());

        view.getBtnCancelar().addActionListener(e -> {
            view.getTblRegistrosMedicos().clearSelection();
            configurarEstadoInicial();
        });

        view.getBtnPesquisar().addActionListener(e -> filtrar(view.getTxtPesquisar().getText()));

        view.getTblRegistrosMedicos().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int linha = view.getTblRegistrosMedicos().getSelectedRow();
                if (linha >= 0 && linha < listaAtual.size()) {
                    preencherFormulario(listaAtual.get(linha));
                    setCamposHabilitados(false);
                    view.getBtnNovo().setEnabled(podeEditarClinico);
                    view.getBtnSalvar().setEnabled(false);
                    view.getBtnCancelar().setEnabled(true);
                }
            }
        });
    }

    private void preencherVeterinarioLogado() {
        if (contaLogada == null) return;
        Funcionario f = funcionarioDAO.buscarPorId(contaLogada.getIdFuncionario());
        if (f != null) {
            Pessoa p = pessoaDAO.buscarPorId(f.getIdPessoa());
            String nome = (p != null) ? p.getNome() : "Func. #" + f.getIdFuncionario();
            String crmv = (f.getCrmv() != null && !f.getCrmv().isEmpty()) ? " (" + f.getCrmv() + ")" : "";
            view.getTxtVeterinario().setText(nome + crmv);
        }
    }

    private void salvar() {
        try {
            Object itemCao = view.getCbCao().getSelectedItem();
            if (!(itemCao instanceof Cao)) {
                throw new NegocioException("Selecione um cão.");
            }
            Cao cao = (Cao) itemCao;

            RegistroMedico reg = new RegistroMedico();
            reg.setIdCao(cao.getIdCao());
            reg.setIdFuncionario(contaLogada != null ? contaLogada.getIdFuncionario() : 1);
            reg.setTipoAtendimento((String) view.getCbTipo().getSelectedItem());

            String dataStr = view.getTxtDataAtendimento().getText();
            if (dataStr != null && !dataStr.trim().isEmpty()) {
                try {
                    reg.setDataAtendimento(LocalDate.parse(dataStr.trim(), formatter));
                } catch (DateTimeParseException ex) {
                    throw new NegocioException("Data de atendimento inválida (use dd/MM/aaaa).");
                }
            } else {
                reg.setDataAtendimento(LocalDate.now());
            }

            String retornoStr = view.getTxtProximoRetorno().getText();
            if (retornoStr != null && !retornoStr.trim().isEmpty()) {
                try {
                    reg.setDataProximaDose(LocalDate.parse(retornoStr.trim(), formatter));
                } catch (DateTimeParseException ex) {
                    throw new NegocioException("Data de próximo retorno inválida (use dd/MM/aaaa).");
                }
            }

            String diag = view.getTxtDiagnostico().getText().trim();
            String med = view.getTxtMedicacao().getText().trim();
            String obs = view.getTxtObservacoes().getText().trim();
            if (diag.isEmpty() && obs.isEmpty()) {
                throw new NegocioException("Informe o diagnóstico/procedimento ou observações clínicas.");
            }

            StringBuilder desc = new StringBuilder();
            if (!diag.isEmpty()) desc.append("Diagnóstico: ").append(diag).append(". ");
            if (!med.isEmpty()) desc.append("Medicação/Vacina: ").append(med).append(". ");
            if (!obs.isEmpty()) desc.append("Obs: ").append(obs);
            reg.setDescricao(desc.toString().trim());
            reg.setTipoAlerta("Nenhum");

            registroMedicoService.registrarAtendimento(reg);
            JOptionPane.showMessageDialog(view, "Atendimento médico registrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            carregarTabela();
            configurarEstadoInicial();
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(view, ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Erro ao salvar atendimento: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void carregarCaes() {
        view.getCbCao().removeAllItems();
        for (Cao c : caoService.listarTodos()) {
            view.getCbCao().addItem(c);
        }
    }

    private void carregarTabela() {
        atualizarTabela(registroMedicoDAO.listarTodos());
    }

    private void filtrar(String termo) {
        List<RegistroMedico> todos = registroMedicoDAO.listarTodos();
        if (termo == null || termo.trim().isEmpty()) {
            atualizarTabela(todos);
            return;
        }
        String f = termo.trim().toLowerCase();
        List<RegistroMedico> filtrados = new ArrayList<>();
        for (RegistroMedico r : todos) {
            String nomeCao = obterNomeCao(r.getIdCao()).toLowerCase();
            String tipo = r.getTipoAtendimento() != null ? r.getTipoAtendimento().toLowerCase() : "";
            String vet = obterNomeFuncionario(r.getIdFuncionario()).toLowerCase();
            if (nomeCao.contains(f) || tipo.contains(f) || vet.contains(f)) {
                filtrados.add(r);
            }
        }
        atualizarTabela(filtrados);
    }

    private void atualizarTabela(List<RegistroMedico> lista) {
        this.listaAtual = lista;
        DefaultTableModel model = (DefaultTableModel) view.getTblRegistrosMedicos().getModel();
        model.setRowCount(0);
        for (RegistroMedico r : lista) {
            String dataStr = r.getDataAtendimento() != null ? r.getDataAtendimento().format(formatter) : "-";
            String retStr = r.getDataProximaDose() != null ? r.getDataProximaDose().format(formatter) : "-";
            String resp = obterNomeFuncionario(r.getIdFuncionario());
            model.addRow(new Object[]{
                r.getIdRegistro(),
                obterNomeCao(r.getIdCao()),
                r.getTipoAtendimento(),
                dataStr,
                retStr,
                resp,
                resp
            });
        }
    }

    private void preencherFormulario(RegistroMedico r) {
        view.getTxtId().setText(String.valueOf(r.getIdRegistro()));
        for (int i = 0; i < view.getCbCao().getItemCount(); i++) {
            Object item = view.getCbCao().getItemAt(i);
            if (item instanceof Cao && ((Cao) item).getIdCao() == r.getIdCao()) {
                view.getCbCao().setSelectedIndex(i);
                break;
            }
        }
        view.getCbTipo().setSelectedItem(r.getTipoAtendimento());
        view.getTxtDataAtendimento().setText(r.getDataAtendimento() != null ? r.getDataAtendimento().format(formatter) : "");
        view.getTxtProximoRetorno().setText(r.getDataProximaDose() != null ? r.getDataProximaDose().format(formatter) : "");
        view.getTxtVeterinario().setText(obterNomeFuncionario(r.getIdFuncionario()));
        view.getTxtDiagnostico().setText("");
        view.getTxtMedicacao().setText("");
        view.getTxtObservacoes().setText(r.getDescricao());
    }

    private void limparCampos() {
        view.getTxtId().setText("");
        view.getTxtDataAtendimento().setText("");
        view.getTxtProximoRetorno().setText("");
        view.getTxtVeterinario().setText("");
        view.getTxtDiagnostico().setText("");
        view.getTxtMedicacao().setText("");
        view.getTxtObservacoes().setText("");
    }

    private void setCamposHabilitados(boolean hab) {
        view.getCbCao().setEnabled(hab);
        view.getCbTipo().setEnabled(hab);
        view.getTxtDataAtendimento().setEnabled(hab);
        view.getTxtProximoRetorno().setEnabled(hab);
        view.getTxtVeterinario().setEnabled(hab);
        view.getTxtDiagnostico().setEnabled(hab);
        view.getTxtMedicacao().setEnabled(hab);
        view.getTxtObservacoes().setEnabled(hab);
    }

    private String obterNomeCao(int idCao) {
        try { return caoService.buscarPorId(idCao).getNome(); } catch (Exception e) { return "Cão #" + idCao; }
    }

    private String obterNomeFuncionario(int idFunc) {
        Funcionario f = funcionarioDAO.buscarPorId(idFunc);
        if (f != null) {
            Pessoa p = pessoaDAO.buscarPorId(f.getIdPessoa());
            if (p != null) return p.getNome();
        }
        return "Func. #" + idFunc;
    }
}