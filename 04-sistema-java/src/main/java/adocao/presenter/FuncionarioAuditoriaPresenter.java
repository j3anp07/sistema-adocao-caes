package adocao.presenter;

import adocao.dao.ContaAcessoDAO;
import adocao.dao.EnderecoDAO;
import adocao.dao.FuncionarioDAO;
import adocao.dao.PessoaDAO;
import adocao.exception.NegocioException;
import adocao.model.ContaAcesso;
import adocao.model.Endereco;
import adocao.model.Funcionario;
import adocao.model.Pessoa;
import adocao.service.AutenticacaoFuncionarioService;
import adocao.view.FuncionarioAuditoriaView;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioAuditoriaPresenter {

    private final FuncionarioAuditoriaView view;
    private final AutenticacaoFuncionarioService authService;
    private final FuncionarioDAO funcionarioDAO;
    private final ContaAcessoDAO contaAcessoDAO;
    private final PessoaDAO pessoaDAO;
    private final EnderecoDAO enderecoDAO;
    private final ContaAcesso contaLogada;

    private List<Funcionario> listaAtual = new ArrayList<>();
    private Funcionario selecionado;

    public FuncionarioAuditoriaPresenter(FuncionarioAuditoriaView view,
                                         AutenticacaoFuncionarioService authService,
                                         FuncionarioDAO funcionarioDAO,
                                         ContaAcessoDAO contaAcessoDAO,
                                         PessoaDAO pessoaDAO,
                                         EnderecoDAO enderecoDAO,
                                         ContaAcesso contaLogada) {
        this.view = view;
        this.authService = authService;
        this.funcionarioDAO = funcionarioDAO;
        this.contaAcessoDAO = contaAcessoDAO;
        this.pessoaDAO = pessoaDAO;
        this.enderecoDAO = enderecoDAO;
        this.contaLogada = contaLogada;

        configurarEventos();
        carregarTabela();
        estadoInicial();
    }

    private void estadoInicial() {
        selecionado = null;
        limparCampos();
        setCamposHabilitados(false);
        view.getBtnNovo().setEnabled(true);
        view.getBtnSalvar().setEnabled(false);
        view.getBtnEditar().setEnabled(false);
        view.getBtnInativar().setEnabled(false);
        view.getBtnCancelar().setEnabled(false);
    }

    private void configurarEventos() {
        view.getBtnNovo().addActionListener(e -> {
            selecionado = null;
            view.getTblFuncionarios().clearSelection();
            limparCampos();
            setCamposHabilitados(true);
            view.getBtnNovo().setEnabled(false);
            view.getBtnSalvar().setEnabled(true);
            view.getBtnEditar().setEnabled(false);
            view.getBtnInativar().setEnabled(false);
            view.getBtnCancelar().setEnabled(true);
        });

        view.getBtnEditar().addActionListener(e -> {
            if (selecionado != null) {
                setCamposHabilitados(true);
                view.getTxtCPF().setEnabled(false);
                view.getBtnNovo().setEnabled(false);
                view.getBtnSalvar().setEnabled(true);
                view.getBtnEditar().setEnabled(false);
                view.getBtnCancelar().setEnabled(true);
            }
        });

        view.getBtnSalvar().addActionListener(e -> salvar());

        view.getBtnInativar().addActionListener(e -> inativar());

        view.getBtnCancelar().addActionListener(e -> {
            view.getTblFuncionarios().clearSelection();
            estadoInicial();
        });

        view.getBtnPesquisar().addActionListener(e -> filtrar(view.getTxtPesquisar().getText()));

        view.getTblFuncionarios().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int linha = view.getTblFuncionarios().getSelectedRow();
                if (linha >= 0 && linha < listaAtual.size()) {
                    selecionado = listaAtual.get(linha);
                    preencherFormulario(selecionado);
                    setCamposHabilitados(false);
                    view.getBtnNovo().setEnabled(true);
                    view.getBtnSalvar().setEnabled(false);
                    view.getBtnEditar().setEnabled(true);
                    view.getBtnInativar().setEnabled("S".equalsIgnoreCase(selecionado.getAtivo()));
                    view.getBtnCancelar().setEnabled(true);
                }
            }
        });
    }

    private void salvar() {
        try {
            String nome = view.getTxtNome().getText().trim();
            String cpf = view.getTxtCPF().getText().replaceAll("\\D", "");
            String telefoneLimpo = view.getTxtTelefone().getText().replaceAll("\\D", "");
            String telefone = telefoneLimpo.isEmpty() ? null : telefoneLimpo;
            String email = view.getTxtEmail().getText().trim();
            String cargo = (String) view.getCbCargo().getSelectedItem();
            String login = view.getTxtLogin().getText().trim();
            String senha = new String(view.getTxtSenha().getPassword()).trim();
            String ativo = view.getChkAtivo().isSelected() ? "S" : "N";

            if (nome.isEmpty() || cpf.length() != 11 || login.isEmpty()) {
                throw new NegocioException("Nome, CPF válido (11 dígitos) e Login são obrigatórios.");
            }

            if (selecionado == null) {
                if (senha.isEmpty()) {
                    throw new NegocioException("A senha inicial é obrigatória para novo funcionário.");
                }
                if (contaAcessoDAO.buscarPorLogin(login) != null) {
                    throw new NegocioException("Já existe uma conta com este login.");
                }

                // CEP sem hífen (8 dígitos) para respeitar CHAR(8) do banco
                Endereco end = enderecoDAO.salvar(new Endereco(0, "Endereço Institucional", "S/N", "Centro", "Alegre", "ES", "29500000", ""));
                Pessoa p = pessoaDAO.salvar(new Pessoa(0, nome, cpf, LocalDate.of(1990, 1, 1), telefone, email, end.getIdEndereco()));
                Funcionario f = authService.cadastrarFuncionario(new Funcionario(0, p.getIdPessoa(), cargo, null, LocalDate.now(), ativo, null, null));
                contaAcessoDAO.salvar(new ContaAcesso(0, f.getIdFuncionario(), login, senha, ativo, 0, null));

                authService.registrarAuditoria(contaLogada != null ? contaLogada.getIdFuncionario() : null,
                        "funcionario", f.getIdFuncionario(), "cadastro", "-", nome + " (" + cargo + ")", "Novo funcionário");
            } else {
                Pessoa p = pessoaDAO.buscarPorId(selecionado.getIdPessoa());
                if (p != null) {
                    p.setNome(nome);
                    p.setTelefone(telefone);
                    p.setEmail(email);
                    pessoaDAO.atualizar(p);
                }
                selecionado.setCargo(cargo);
                selecionado.setAtivo(ativo);
                funcionarioDAO.atualizar(selecionado);

                ContaAcesso conta = contaAcessoDAO.buscarPorIdFuncionario(selecionado.getIdFuncionario());
                if (conta != null) {
                    conta.setLogin(login);
                    if (!senha.isEmpty()) {
                        conta.setSenhaHash(senha);
                    }
                    conta.setAtivo(ativo);
                    contaAcessoDAO.atualizar(conta);
                }

                authService.registrarAuditoria(contaLogada != null ? contaLogada.getIdFuncionario() : null,
                        "funcionario", selecionado.getIdFuncionario(), "atualizacao", "-", nome + " (" + cargo + ")", "Edição de cadastro");
            }

            JOptionPane.showMessageDialog(view, "Dados do funcionário salvos com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            carregarTabela();
            estadoInicial();
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(view, ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Erro ao salvar funcionário: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void inativar() {
        if (selecionado == null) return;
        String motivo = JOptionPane.showInputDialog(view, "Informe o motivo da inativação:", "Inativar Funcionário", JOptionPane.QUESTION_MESSAGE);
        if (motivo == null || motivo.trim().isEmpty()) return;

        selecionado.setAtivo("N");
        selecionado.setDataInativacao(LocalDate.now());
        selecionado.setMotivoInativacao(motivo.trim());
        funcionarioDAO.atualizar(selecionado);

        ContaAcesso conta = contaAcessoDAO.buscarPorIdFuncionario(selecionado.getIdFuncionario());
        if (conta != null) {
            conta.setAtivo("N");
            contaAcessoDAO.atualizar(conta);
        }

        authService.registrarAuditoria(contaLogada != null ? contaLogada.getIdFuncionario() : null,
                "funcionario", selecionado.getIdFuncionario(), "ativo", "S", "N", motivo.trim());

        carregarTabela();
        estadoInicial();
    }

    private void carregarTabela() {
        atualizarTabela(funcionarioDAO.listarTodos());
    }

    private void filtrar(String termo) {
        List<Funcionario> todos = funcionarioDAO.listarTodos();
        if (termo == null || termo.trim().isEmpty()) {
            atualizarTabela(todos);
            return;
        }
        String t = termo.trim().toLowerCase();
        List<Funcionario> filtrados = new ArrayList<>();
        for (Funcionario f : todos) {
            Pessoa p = pessoaDAO.buscarPorId(f.getIdPessoa());
            ContaAcesso c = contaAcessoDAO.buscarPorIdFuncionario(f.getIdFuncionario());
            String nome = p != null ? p.getNome().toLowerCase() : "";
            String cpf = p != null ? p.getCpf().toLowerCase() : "";
            String cargo = f.getCargo() != null ? f.getCargo().toLowerCase() : "";
            String login = c != null ? c.getLogin().toLowerCase() : "";
            if (nome.contains(t) || cpf.contains(t) || cargo.contains(t) || login.contains(t)) {
                filtrados.add(f);
            }
        }
        atualizarTabela(filtrados);
    }

    private void atualizarTabela(List<Funcionario> lista) {
        this.listaAtual = lista;
        DefaultTableModel model = (DefaultTableModel) view.getTblFuncionarios().getModel();
        model.setRowCount(0);
        for (Funcionario f : lista) {
            Pessoa p = pessoaDAO.buscarPorId(f.getIdPessoa());
            ContaAcesso c = contaAcessoDAO.buscarPorIdFuncionario(f.getIdFuncionario());
            model.addRow(new Object[]{
                    f.getIdFuncionario(),
                    p != null ? p.getNome() : "-",
                    p != null ? p.getCpf() : "-",
                    f.getCargo(),
                    c != null ? c.getLogin() : "-",
                    f.getCargo() != null ? f.getCargo().toUpperCase() : "-",
                    "S".equalsIgnoreCase(f.getAtivo()) ? "Sim" : "Não"
            });
        }
    }

    private void preencherFormulario(Funcionario f) {
        view.getTxtId().setText(String.valueOf(f.getIdFuncionario()));
        Pessoa p = pessoaDAO.buscarPorId(f.getIdPessoa());
        if (p != null) {
            view.getTxtNome().setText(p.getNome());
            view.getTxtCPF().setText(p.getCpf());
            view.getTxtTelefone().setText(p.getTelefone());
            view.getTxtEmail().setText(p.getEmail());
        }
        view.getCbCargo().setSelectedItem(f.getCargo());
        view.getChkAtivo().setSelected("S".equalsIgnoreCase(f.getAtivo()));
        ContaAcesso c = contaAcessoDAO.buscarPorIdFuncionario(f.getIdFuncionario());
        if (c != null) {
            view.getTxtLogin().setText(c.getLogin());
            view.getTxtSenha().setText("");
        }
    }

    private void limparCampos() {
        view.getTxtId().setText("");
        view.getTxtNome().setText("");
        view.getTxtCPF().setValue(null);
        view.getTxtTelefone().setValue(null);
        view.getTxtEmail().setText("");
        view.getTxtLogin().setText("");
        view.getTxtSenha().setText("");
        view.getChkAtivo().setSelected(true);
    }

    private void setCamposHabilitados(boolean hab) {
        view.getTxtNome().setEnabled(hab);
        view.getTxtCPF().setEnabled(hab);
        view.getTxtTelefone().setEnabled(hab);
        view.getTxtEmail().setEnabled(hab);
        view.getCbCargo().setEnabled(hab);
        view.getCbPerfil().setEnabled(hab);
        view.getTxtLogin().setEnabled(hab);
        view.getTxtSenha().setEnabled(hab);
        view.getChkAtivo().setEnabled(hab);
    }
}