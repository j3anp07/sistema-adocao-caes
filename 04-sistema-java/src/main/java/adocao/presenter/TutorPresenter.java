package adocao.presenter;


import adocao.dao.EnderecoDAO;
import adocao.dao.PessoaDAO;
import adocao.dao.TutorDAO;
import adocao.exception.NegocioException;
import adocao.model.AvaliacaoTutor;
import adocao.model.Endereco;
import adocao.model.Pessoa;
import adocao.model.Tutor;
import adocao.presenter.state.InicialTutorState;
import adocao.presenter.state.TutorState;
import adocao.presenter.state.VisualizarTutorState;
import adocao.service.TutorService;
import adocao.view.TutorView;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class TutorPresenter {

    private final TutorView view;
    private final TutorService tutorService;
    private final TutorDAO tutorDAO;
    private final PessoaDAO pessoaDAO;
    private final EnderecoDAO enderecoDAO;
    private final int idFuncionarioLogado;

    private TutorState state;
    private Tutor tutorSelecionado;
    private Pessoa pessoaSelecionada;
    private Endereco enderecoSelecionado;

    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public TutorPresenter(TutorView view,
                          TutorService tutorService,
                          TutorDAO tutorDAO,
                          PessoaDAO pessoaDAO,
                          EnderecoDAO enderecoDAO,
                          int idFuncionarioLogado) {
        this.view = view;
        this.tutorService = tutorService;
        this.tutorDAO = tutorDAO;
        this.pessoaDAO = pessoaDAO;
        this.enderecoDAO = enderecoDAO;
        this.idFuncionarioLogado = idFuncionarioLogado;

        inicializarEventos();
        carregarTabela("");
        setState(new InicialTutorState(this));
    }

    private void inicializarEventos() {
        view.getBtnPesquisar().addActionListener(e -> carregarTabela(view.getTxtPesquisar().getText().trim()));
        view.getBtnNovo().addActionListener(e -> executarAcao(() -> state.novo()));
        view.getBtnSalvar().addActionListener(e -> executarAcao(() -> state.salvar()));
        view.getBtnEditar().addActionListener(e -> executarAcao(() -> state.editar()));
        view.getBtnAvaliar().addActionListener(e -> executarAcao(() -> state.avaliar()));
        view.getBtnInativar().addActionListener(e -> executarAcao(() -> state.inativar()));
        view.getBtnCancelar().addActionListener(e -> executarAcao(() -> state.cancelar()));

        view.getTblTutores().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && view.getTblTutores().getSelectedRow() != -1) {
                selecionarTutorDaTabela();
            }
        });
    }

    private void executarAcao(Runnable acao) {
        try {
            acao.run();
        } catch (NegocioException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(view, ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Erro inesperado: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void carregarTabela(String filtro) {
        DefaultTableModel model = (DefaultTableModel) view.getTblTutores().getModel();
        model.setRowCount(0);

        List<Tutor> tutores = tutorService.listarTodos();
        String termo = filtro.toLowerCase();

        for (Tutor t : tutores) {
            Pessoa p = pessoaDAO.buscarPorId(t.getIdPessoa());
            Endereco end = (p != null) ? enderecoDAO.buscarPorId(p.getIdEndereco()) : null;

            String nome = (p != null && p.getNome() != null) ? p.getNome() : "";
            String cpf = (p != null && p.getCpf() != null) ? p.getCpf() : "";
            String status = (t.getStatusAptidao() != null) ? t.getStatusAptidao() : "";

            if (!termo.isEmpty()
                    && !nome.toLowerCase().contains(termo)
                    && !cpf.toLowerCase().contains(termo)
                    && !status.toLowerCase().contains(termo)) {
                continue;
            }

            String telefone = (p != null) ? p.getTelefone() : "";
            String cidadeUf = (end != null) ? end.getCidade() + "/" + end.getUf() : "";

            model.addRow(new Object[]{
                t.getIdTutor(),
                nome,
                cpf,
                telefone,
                cidadeUf,
                t.getTipoMoradia(),
                String.format("R$ %.2f", t.getRenda()),
                status,
                "S".equalsIgnoreCase(t.getAtivo()) ? "Sim" : "Não"
            });
        }
    }

    private void selecionarTutorDaTabela() {
        int linha = view.getTblTutores().getSelectedRow();
        if (linha < 0) return;

        int idTutor = (int) view.getTblTutores().getValueAt(linha, 0);
        tutorSelecionado = tutorService.buscarPorId(idTutor);
        pessoaSelecionada = pessoaDAO.buscarPorId(tutorSelecionado.getIdPessoa());
        enderecoSelecionado = (pessoaSelecionada != null)
                ? enderecoDAO.buscarPorId(pessoaSelecionada.getIdEndereco())
                : null;

        preencherCampos();
        setState(new VisualizarTutorState(this));
    }

    private void preencherCampos() {
        view.getTxtId().setText(String.valueOf(tutorSelecionado.getIdTutor()));

        if (pessoaSelecionada != null) {
            view.getTxtNome().setText(pessoaSelecionada.getNome());
            view.getTxtCPF().setText(pessoaSelecionada.getCpf());
            view.getTxtNascimento().setText(
                    pessoaSelecionada.getDataNascimento() != null
                            ? pessoaSelecionada.getDataNascimento().format(dateFormatter)
                            : ""
            );
            view.getTxtTelefone().setText(pessoaSelecionada.getTelefone());
            view.getTxtEmail().setText(pessoaSelecionada.getEmail());
        }

        if (enderecoSelecionado != null) {
            view.getTxtCEP().setText(enderecoSelecionado.getCep());
            view.getTxtLogradouro().setText(enderecoSelecionado.getLogradouro());
            view.getTxtNumero().setText(enderecoSelecionado.getNumero());
            view.getTxtComplemento().setText(enderecoSelecionado.getComplemento());
            view.getTxtBairro().setText(enderecoSelecionado.getBairro());
            view.getTxtCidade().setText(enderecoSelecionado.getCidade());
            view.getCbUF().setSelectedItem(enderecoSelecionado.getUf());
        }

        view.getTxtOcupacao().setText(tutorSelecionado.getOcupacao());
        view.getTxtRenda().setText(String.format("%.2f", tutorSelecionado.getRenda()));
        view.getCbMoradia().setSelectedItem(tutorSelecionado.getTipoMoradia());
        view.getCbStatus().setSelectedItem(tutorSelecionado.getStatusAptidao());
        view.getTxtObservacoes().setText(tutorSelecionado.getObservacoesAnimais());

        // Carrega última avaliação, se houver
        List<AvaliacaoTutor> avaliacoes = tutorService.listarAvaliacoesDoTutor(tutorSelecionado.getIdTutor());
        if (avaliacoes != null && !avaliacoes.isEmpty()) {
            AvaliacaoTutor ultima = avaliacoes.get(avaliacoes.size() - 1);
            view.getCbResultadoAvaliacao().setSelectedItem(ultima.getResultado());
            view.getTxtParecerAvaliacao().setText(ultima.getJustificativa());
        } else {
            view.getCbResultadoAvaliacao().setSelectedIndex(0);
            view.getTxtParecerAvaliacao().setText("");
        }
    }

    public void executarCadastro() {
        Endereco endereco = montarEndereco(new Endereco());
        Pessoa pessoa = montarPessoa(new Pessoa());
        Tutor tutor = montarTutor(new Tutor());

        tutorService.cadastrarTutorCompleto(endereco, pessoa, tutor);

        JOptionPane.showMessageDialog(view, "Tutor cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        limparCampos();
        carregarTabela("");
        setState(new InicialTutorState(this));
    }

    public void executarAtualizacao() {
        if (tutorSelecionado == null || pessoaSelecionada == null || enderecoSelecionado == null) {
            throw new NegocioException("Selecione um tutor válido para editar.");
        }

        montarEndereco(enderecoSelecionado);
        montarPessoa(pessoaSelecionada);
        montarTutor(tutorSelecionado);

        enderecoDAO.atualizar(enderecoSelecionado);
        pessoaDAO.atualizar(pessoaSelecionada);
        tutorDAO.atualizar(tutorSelecionado);

        JOptionPane.showMessageDialog(view, "Dados do tutor atualizados com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        carregarTabela("");
        setState(new VisualizarTutorState(this));
    }

    public void executarAvaliacao() {
        if (tutorSelecionado == null) {
            throw new NegocioException("Selecione um tutor para registrar a avaliação.");
        }

        String resultado = (String) view.getCbResultadoAvaliacao().getSelectedItem();
        String justificativa = view.getTxtParecerAvaliacao().getText().trim();

        if (justificativa.isEmpty()) {
            throw new NegocioException("Informe o parecer/justificativa da avaliação.");
        }

        AvaliacaoTutor avaliacao = new AvaliacaoTutor();
        avaliacao.setIdTutor(tutorSelecionado.getIdTutor());
        avaliacao.setIdFuncionario(idFuncionarioLogado);
        avaliacao.setResultado(resultado);
        avaliacao.setDataAvaliacao(LocalDate.now());
        avaliacao.setJustificativa(justificativa);

        tutorService.registrarAvaliacao(avaliacao);

        JOptionPane.showMessageDialog(view, "Avaliação registrada! Status atualizado para: " + resultado, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        tutorSelecionado.setStatusAptidao(resultado);
        view.getCbStatus().setSelectedItem(resultado);
        carregarTabela("");
    }

    public void executarInativacao() {
        if (tutorSelecionado == null) {
            throw new NegocioException("Selecione um tutor para inativar.");
        }
        if ("N".equalsIgnoreCase(tutorSelecionado.getAtivo())) {
            throw new NegocioException("Este tutor já está inativo.");
        }

        String motivo = JOptionPane.showInputDialog(view, "Informe o motivo da inativação:", "Inativar Tutor", JOptionPane.QUESTION_MESSAGE);
        if (motivo == null) return; // Cancelou o diálogo
        if (motivo.trim().isEmpty()) {
            throw new NegocioException("O motivo da inativação é obrigatório.");
        }

        tutorSelecionado.setAtivo("N");
        tutorSelecionado.setDataInativacao(LocalDate.now());
        tutorSelecionado.setMotivoInativacao(motivo.trim());
        tutorDAO.atualizar(tutorSelecionado);

        JOptionPane.showMessageDialog(view, "Tutor inativado com sucesso.", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        limparCampos();
        carregarTabela("");
        setState(new InicialTutorState(this));
    }

    private Endereco montarEndereco(Endereco e) {
        e.setCep(view.getTxtCEP().getText().replaceAll("\\D", ""));
        e.setLogradouro(view.getTxtLogradouro().getText().trim());
        e.setNumero(view.getTxtNumero().getText().trim());
        e.setComplemento(view.getTxtComplemento().getText().trim());
        e.setBairro(view.getTxtBairro().getText().trim());
        e.setCidade(view.getTxtCidade().getText().trim());
        e.setUf((String) view.getCbUF().getSelectedItem());
        return e;
    }

    private Pessoa montarPessoa(Pessoa p) {
        p.setNome(view.getTxtNome().getText().trim());
        p.setCpf(view.getTxtCPF().getText().replaceAll("\\D", ""));
        p.setTelefone(view.getTxtTelefone().getText().trim());
        p.setEmail(view.getTxtEmail().getText().trim());

        String dataStr = view.getTxtNascimento().getText().trim();
        if (!dataStr.isEmpty()) {
            try {
                p.setDataNascimento(LocalDate.parse(dataStr, dateFormatter));
            } catch (DateTimeParseException ex) {
                throw new NegocioException("Data de nascimento inválida. Use o formato dd/MM/aaaa.");
            }
        }
        return p;
    }

    private Tutor montarTutor(Tutor t) {
        t.setOcupacao(view.getTxtOcupacao().getText().trim());
        t.setTipoMoradia((String) view.getCbMoradia().getSelectedItem());
        t.setStatusAptidao((String) view.getCbStatus().getSelectedItem());
        t.setObservacoesAnimais(view.getTxtObservacoes().getText().trim());

        String rendaStr = view.getTxtRenda().getText().trim().replace(".", "").replace(",", ".");
        try {
            t.setRenda(rendaStr.isEmpty() ? 0.0 : Double.parseDouble(rendaStr));
        } catch (NumberFormatException ex) {
            throw new NegocioException("Valor de renda inválido.");
        }
        return t;
    }

    public void limparCampos() {
        tutorSelecionado = null;
        pessoaSelecionada = null;
        enderecoSelecionado = null;

        view.getTblTutores().clearSelection();
        view.getTxtId().setText("");
        view.getTxtNome().setText("");
        view.getTxtCPF().setValue(null);
        view.getTxtNascimento().setValue(null);
        view.getTxtTelefone().setValue(null);
        view.getTxtEmail().setText("");
        view.getTxtCEP().setValue(null);
        view.getTxtLogradouro().setText("");
        view.getTxtNumero().setText("");
        view.getTxtComplemento().setText("");
        view.getTxtBairro().setText("");
        view.getTxtCidade().setText("");
        view.getCbUF().setSelectedIndex(0);
        view.getTxtOcupacao().setText("");
        view.getTxtRenda().setValue(null);
        view.getCbMoradia().setSelectedIndex(0);
        view.getCbStatus().setSelectedItem("Pendente");
        view.getTxtObservacoes().setText("");
        view.getCbResultadoAvaliacao().setSelectedIndex(0);
        view.getTxtParecerAvaliacao().setText("");
    }

    public void habilitarCamposCadastro(boolean habilitar) {
        view.getTxtNome().setEnabled(habilitar);
        view.getTxtCPF().setEnabled(habilitar);
        view.getTxtNascimento().setEnabled(habilitar);
        view.getTxtTelefone().setEnabled(habilitar);
        view.getTxtEmail().setEnabled(habilitar);
        view.getTxtCEP().setEnabled(habilitar);
        view.getTxtLogradouro().setEnabled(habilitar);
        view.getTxtNumero().setEnabled(habilitar);
        view.getTxtComplemento().setEnabled(habilitar);
        view.getTxtBairro().setEnabled(habilitar);
        view.getTxtCidade().setEnabled(habilitar);
        view.getCbUF().setEnabled(habilitar);
        view.getTxtOcupacao().setEnabled(habilitar);
        view.getTxtRenda().setEnabled(habilitar);
        view.getCbMoradia().setEnabled(habilitar);
        view.getCbStatus().setEnabled(habilitar);
        view.getTxtObservacoes().setEnabled(habilitar);
    }

    public void habilitarCamposAvaliacao(boolean habilitar) {
        view.getCbResultadoAvaliacao().setEnabled(habilitar);
        view.getTxtParecerAvaliacao().setEnabled(habilitar);
    }

    public void setState(TutorState state) {
        this.state = state;
    }

    public TutorView getView() {
        return view;
    }
}