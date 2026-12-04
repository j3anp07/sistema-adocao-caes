package adocao.presenter;

import adocao.dao.FuncionarioDAO;
import adocao.dao.PessoaDAO;
import adocao.exception.NegocioException;
import adocao.model.Adocao;
import adocao.model.Cao;
import adocao.model.ContaAcesso;
import adocao.model.Devolucao;
import adocao.model.Funcionario;
import adocao.model.Pessoa;
import adocao.model.Tutor;
import adocao.observer.EventoSistemaObserver;
import adocao.presenter.state.AdocaoEstadoDevolucao;
import adocao.presenter.state.AdocaoEstadoInclusao;
import adocao.presenter.state.AdocaoEstadoInicial;
import adocao.presenter.state.AdocaoEstadoVisualizacao;
import adocao.presenter.state.EstadoFormularioPresenter;
import adocao.service.AdocaoService;
import adocao.service.CaoService;
import adocao.service.TutorService;
import adocao.view.AdocaoView;

import javax.swing.JOptionPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class AdocaoPresenter implements EventoSistemaObserver {

    private final AdocaoView view;
    private final AdocaoService adocaoService;
    private final CaoService caoService;
    private final TutorService tutorService;
    private final PessoaDAO pessoaDAO;
    private final FuncionarioDAO funcionarioDAO;
    private final ContaAcesso contaLogada;

    private EstadoFormularioPresenter estadoAtual;
    private List<Adocao> listaAtualAdocoes;
    private Adocao adocaoSelecionada;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // Classe auxiliar interna para exibir "Nome (CPF)" no JComboBox mantendo o objeto Tutor
    private static class ItemTutorCombo {
        private final Tutor tutor;
        private final String descricao;

        public ItemTutorCombo(Tutor tutor, String descricao) {
            this.tutor = tutor;
            this.descricao = descricao;
        }

        public Tutor getTutor() {
            return tutor;
        }

        @Override
        public String toString() {
            return descricao;
        }
    }

    public AdocaoPresenter(AdocaoView view, AdocaoService adocaoService, CaoService caoService,
                           TutorService tutorService, PessoaDAO pessoaDAO,
                           FuncionarioDAO funcionarioDAO, ContaAcesso contaLogada) {
        this.view = view;
        this.adocaoService = adocaoService;
        this.caoService = caoService;
        this.tutorService = tutorService;
        this.pessoaDAO = pessoaDAO;
        this.funcionarioDAO = funcionarioDAO;
        this.contaLogada = contaLogada;
        this.listaAtualAdocoes = new ArrayList<Adocao>();

        this.view.setLocationRelativeTo(null);
        configurarEventos();
        setEstado(new AdocaoEstadoInicial(this));
        carregarTabela();
    }

    public void setEstado(EstadoFormularioPresenter novoEstado) {
        this.estadoAtual = novoEstado;
        this.estadoAtual.configurarControles();
    }

    private void configurarEventos() {
        
        // Dentro de configurarEventos() no AdocaoPresenter:
        view.getBtnSalvar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Se há uma adoção "Em Andamento" selecionada na tabela, atualiza o status escolhido no combo
                if (adocaoSelecionada != null && "Em Andamento".equalsIgnoreCase(adocaoSelecionada.getSituacao())) {
                    atualizarStatusAdocaoEmAndamento();
                } else {
                    estadoAtual.salvar();
                }
            }
        });
        
        view.getBtnNovaAdocao().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adocaoSelecionada = null;
                view.getTblAdocoes().clearSelection();
                setEstado(new AdocaoEstadoInclusao(AdocaoPresenter.this));
            }
        });

        view.getBtnSalvar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                estadoAtual.salvar();
            }
        });

        view.getBtnConcluirAdocao().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                concluirAdocaoSelecionada();
            }
        });

        view.getBtnRegistrarDevolucao().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (adocaoSelecionada != null) {
                    setEstado(new AdocaoEstadoDevolucao(AdocaoPresenter.this, adocaoSelecionada));
                }
            }
        });

        view.getBtnCancelar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adocaoSelecionada = null;
                view.getTblAdocoes().clearSelection();
                estadoAtual.cancelar();
            }
        });

        view.getBtnPesquisar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                filtrarTabelaLocal(view.getTxtPesquisar().getText());
            }
        });

        view.getTblAdocoes().getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    int linha = view.getTblAdocoes().getSelectedRow();
                    if (linha >= 0 && linha < listaAtualAdocoes.size()) {
                        adocaoSelecionada = listaAtualAdocoes.get(linha);
                        setEstado(new AdocaoEstadoVisualizacao(AdocaoPresenter.this, adocaoSelecionada));
                    }
                }
            }
        });
    }

    private void concluirAdocaoSelecionada() {
        if (adocaoSelecionada == null) {
            return;
        }
        try {
            boolean termoAssinado = view.getChkTermoAssinado().isSelected();
            adocaoSelecionada.setTermoAssinado(termoAssinado ? "S" : "N");
            if (termoAssinado && adocaoSelecionada.getDataAssinatura() == null) {
                adocaoSelecionada.setDataAssinatura(LocalDate.now());
            }
            adocaoSelecionada.setObservacoes(view.getTxtObservacoes().getText());
            adocaoSelecionada.setSituacao("Concluída");
            adocaoSelecionada.setDataAdocao(LocalDate.now());

            if (contaLogada != null) {
                adocaoSelecionada.setIdFuncionario(contaLogada.getIdFuncionario());
            }

            adocaoService.registrarAdocao(adocaoSelecionada);
            JOptionPane.showMessageDialog(view, "Adoção concluída com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            adocaoSelecionada = null;
            carregarTabela();
            setEstado(new AdocaoEstadoInicial(this));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(view, ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Erro inesperado ao concluir adoção: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void carregarTabela() {
        atualizarTabela(adocaoService.listarTodas());
    }

    private void filtrarTabelaLocal(String termo) {
        List<Adocao> todas = adocaoService.listarTodas();
        if (termo == null || termo.trim().isEmpty()) {
            atualizarTabela(todas);
            return;
        }

        String filtro = termo.trim().toLowerCase();
        List<Adocao> filtradas = new ArrayList<Adocao>();

        for (int i = 0; i < todas.size(); i++) {
            Adocao a = todas.get(i);
            String nomeCao = obterNomeCao(a.getIdCao()).toLowerCase();
            String nomeTutor = obterNomeTutor(a.getIdTutor()).toLowerCase();
            String situacao = (a.getSituacao() != null) ? a.getSituacao().toLowerCase() : "";

            if (nomeCao.contains(filtro) || nomeTutor.contains(filtro) || situacao.contains(filtro)) {
                filtradas.add(a);
            }
        }
        atualizarTabela(filtradas);
    }

    private void atualizarTabela(List<Adocao> adocoes) {
        this.listaAtualAdocoes = adocoes;
        DefaultTableModel model = (DefaultTableModel) view.getTblAdocoes().getModel();
        model.setRowCount(0);

        for (int i = 0; i < adocoes.size(); i++) {
            Adocao a = adocoes.get(i);
            String nomeCao = obterNomeCao(a.getIdCao());
            String nomeTutor = obterNomeTutor(a.getIdTutor());
            String dataAssinaturaStr = (a.getDataAssinatura() != null) ? a.getDataAssinatura().format(formatter) : "-";
            String dataAdocaoStr = (a.getDataAdocao() != null) ? a.getDataAdocao().format(formatter) : "-";
            String responsavel = obterNomeFuncionario(a.getIdFuncionario());

            model.addRow(new Object[]{
                a.getIdAdocao(),
                nomeCao,
                nomeTutor,
                dataAssinaturaStr,
                dataAdocaoStr,
                a.getSituacao(),
                responsavel
            });
        }
    }

    private String obterNomeCao(int idCao) {
        try {
            Cao c = caoService.buscarPorId(idCao);
            return c.getNome();
        } catch (Exception e) {
            return "Cão #" + idCao;
        }
    }
    
    private void atualizarStatusAdocaoEmAndamento() {
        try {
            String novoStatus = (String) view.getCbStatus().getSelectedItem();
            if ("Em Andamento".equalsIgnoreCase(novoStatus)) {
                JOptionPane.showMessageDialog(view, "Selecione 'Concluída' ou 'Cancelada' para alterar o status da adoção.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            boolean termoAssinado = view.getChkTermoAssinado().isSelected();
            if ("Concluída".equalsIgnoreCase(novoStatus) && !termoAssinado) {
                throw new NegocioException("É obrigatório marcar a concordância com o Termo de Responsabilidade.");
            }

            adocaoSelecionada.setTermoAssinado(termoAssinado ? "S" : "N");
            adocaoSelecionada.setSituacao(novoStatus);
            if ("Concluída".equalsIgnoreCase(novoStatus)) {
                adocaoSelecionada.setDataAdocao( LocalDate.now());
            }
            if (contaLogada != null) {
                adocaoSelecionada.setIdFuncionario(contaLogada.getIdFuncionario());
            }

            adocaoService.registrarAdocao(adocaoSelecionada);
            JOptionPane.showMessageDialog(view, "Status da adoção atualizado para: " + novoStatus, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            adocaoSelecionada = null;
            carregarTabela();
            setEstado(new AdocaoEstadoInicial(this));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(view, ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Erro ao atualizar adoção: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String obterNomeTutor(int idTutor) {
        try {
            Tutor t = tutorService.buscarPorId(idTutor);
            Pessoa p = pessoaDAO.buscarPorId(t.getIdPessoa());
            if (p != null) {
                return p.getNome();
            }
            return "Tutor #" + idTutor;
        } catch (Exception e) {
            return "Tutor #" + idTutor;
        }
    }

    private String obterNomeFuncionario(int idFuncionario) {
        try {
            Funcionario f = funcionarioDAO.buscarPorId(idFuncionario);
            if (f != null) {
                Pessoa p = pessoaDAO.buscarPorId(f.getIdPessoa());
                if (p != null) {
                    return p.getNome();
                }
            }
            return "Func. #" + idFuncionario;
        } catch (Exception e) {
            return "Func. #" + idFuncionario;
        }
    }

    public void carregarCombosDisponiveis() {
        view.getCbCao().removeAllItems();
        List<Cao> caesDisponiveis = caoService.listarDisponiveis();
        for (int i = 0; i < caesDisponiveis.size(); i++) {
            view.getCbCao().addItem(caesDisponiveis.get(i));
        }

        view.getCbTutor().removeAllItems();
        List<Tutor> tutoresAptos = tutorService.listarAptos();
        for (int i = 0; i < tutoresAptos.size(); i++) {
            Tutor t = tutoresAptos.get(i);
            String nome = obterNomeTutor(t.getIdTutor());
            view.getCbTutor().addItem(new ItemTutorCombo(t, nome + " (ID " + t.getIdTutor() + ")"));
        }
    }

    public Adocao montarAdocaoDoFormulario() {
        Object itemCao = view.getCbCao().getSelectedItem();
        if (!(itemCao instanceof Cao)) {
            throw new NegocioException("Selecione um cão disponível para adoção.");
        }
        Object itemTutorObj = view.getCbTutor().getSelectedItem();
        if (!(itemTutorObj instanceof ItemTutorCombo)) {
            throw new NegocioException("Selecione um tutor apto.");
        }

        Cao cao = (Cao) itemCao;
        Tutor tutor = ((ItemTutorCombo) itemTutorObj).getTutor();

        Adocao adocao = new Adocao();
        adocao.setIdCao(cao.getIdCao());
        adocao.setIdTutor(tutor.getIdTutor());

        String dataAssinaturaTexto = view.getTxtDataInicio().getText();
        if (dataAssinaturaTexto != null && !dataAssinaturaTexto.trim().isEmpty()) {
            try {
                adocao.setDataAssinatura(LocalDate.parse(dataAssinaturaTexto.trim(), formatter));
            } catch (DateTimeParseException ex) {
                throw new NegocioException("Data inválida. Use o formato dd/MM/aaaa.");
            }
        }

        String dataAdocaoTexto = view.getTxtDataAdocao().getText();
        if (dataAdocaoTexto != null && !dataAdocaoTexto.trim().isEmpty()) {
            try {
                adocao.setDataAdocao(LocalDate.parse(dataAdocaoTexto.trim(), formatter));
            } catch (DateTimeParseException ex) {
                throw new NegocioException("Data de adoção inválida. Use o formato dd/MM/aaaa.");
            }
        } else {
            adocao.setDataAdocao(LocalDate.now());
        }

        adocao.setSituacao((String) view.getCbStatus().getSelectedItem());
        boolean termoAssinado = view.getChkTermoAssinado().isSelected();
        adocao.setTermoAssinado(termoAssinado ? "S" : "N");
        if (termoAssinado && adocao.getDataAssinatura() == null) {
            adocao.setDataAssinatura(LocalDate.now());
        }

        adocao.setObservacoes(view.getTxtObservacoes().getText());

        if (contaLogada != null) {
            adocao.setIdFuncionario(contaLogada.getIdFuncionario());
        }

        return adocao;
    }

    public Devolucao montarDevolucaoDoFormulario(Adocao adocao) {
        Devolucao devolucao = new Devolucao();
        devolucao.setIdAdocao(adocao.getIdAdocao());
        devolucao.setDataDevolucao(LocalDate.now());

        String motivo = view.getTxtMotivoDevolucao().getText();
        String obsDevolucao = view.getTxtObservacoesDevolucao().getText();

        if (obsDevolucao != null && !obsDevolucao.trim().isEmpty()) {
            if (motivo != null && !motivo.trim().isEmpty()) {
                motivo = motivo.trim() + " | Obs: " + obsDevolucao.trim();
            } else {
                motivo = obsDevolucao.trim();
            }
        }

        devolucao.setMotivo(motivo);
        devolucao.setCondicaoSaude(view.getTxtCondicaoSaude().getText());

        if (contaLogada != null) {
            devolucao.setIdFuncionario(contaLogada.getIdFuncionario());
        }

        return devolucao;
    }

    public void preencherFormulario(Adocao a) {
        view.getTxtId().setText(String.valueOf(a.getIdAdocao()));

        view.getCbCao().removeAllItems();
        try {
            Cao c = caoService.buscarPorId(a.getIdCao());
            view.getCbCao().addItem(c);
        } catch (Exception e) {
            view.getCbCao().addItem("Cão #" + a.getIdCao());
        }

        view.getCbTutor().removeAllItems();
        try {
            Tutor t = tutorService.buscarPorId(a.getIdTutor());
            String nome = obterNomeTutor(t.getIdTutor());
            view.getCbTutor().addItem(new ItemTutorCombo(t, nome + " (ID " + t.getIdTutor() + ")"));
        } catch (Exception e) {
            view.getCbTutor().addItem("Tutor #" + a.getIdTutor());
        }

        if (a.getDataAssinatura() != null) {
            view.getTxtDataInicio().setText(a.getDataAssinatura().format(formatter));
        } else {
            view.getTxtDataInicio().setText("");
        }

        if (a.getDataAdocao() != null) {
            view.getTxtDataAdocao().setText(a.getDataAdocao().format(formatter));
        } else {
            view.getTxtDataAdocao().setText("");
        }

        view.getCbStatus().setSelectedItem(a.getSituacao());
        view.getChkTermoAssinado().setSelected("S".equalsIgnoreCase(a.getTermoAssinado()));
        view.getTxtObservacoes().setText(a.getObservacoes());

        view.getTxtMotivoDevolucao().setText("");
        view.getTxtCondicaoSaude().setText("");
        view.getTxtObservacoesDevolucao().setText("");
    }

    public void limparFormulario() {
        view.getTxtId().setText("");
        view.getCbCao().removeAllItems();
        view.getCbTutor().removeAllItems();
        view.getTxtDataInicio().setText("");
        view.getTxtDataAdocao().setText("");
        view.getCbStatus().setSelectedIndex(0);
        view.getChkTermoAssinado().setSelected(false);
        view.getTxtObservacoes().setText("");
        view.getTxtMotivoDevolucao().setText("");
        view.getTxtCondicaoSaude().setText("");
        view.getTxtObservacoesDevolucao().setText("");
    }

    public void setCamposAdocaoHabilitados(boolean habilitado) {
        view.getCbCao().setEnabled(habilitado);
        view.getCbTutor().setEnabled(habilitado);
        view.getTxtDataInicio().setEnabled(habilitado);
        view.getTxtDataAdocao().setEnabled(habilitado);
        view.getCbStatus().setEnabled(habilitado);
        view.getChkTermoAssinado().setEnabled(habilitado);
        view.getTxtObservacoes().setEnabled(habilitado);
    }

    public void setCamposDevolucaoHabilitados(boolean habilitado) {
        view.getTxtMotivoDevolucao().setEnabled(habilitado);
        view.getTxtCondicaoSaude().setEnabled(habilitado);
        view.getTxtObservacoesDevolucao().setEnabled(habilitado);
    }

    public void setBotoesHabilitados(boolean novaAdocao, boolean salvar, boolean concluirAdocao, boolean registrarDevolucao, boolean cancelar) {
        view.getBtnNovaAdocao().setEnabled(novaAdocao);
        view.getBtnSalvar().setEnabled(salvar);
        view.getBtnConcluirAdocao().setEnabled(concluirAdocao);
        view.getBtnRegistrarDevolucao().setEnabled(registrarDevolucao);
        view.getBtnCancelar().setEnabled(cancelar);
    }

    public AdocaoView getView() {
        return view;
    }

    public AdocaoService getAdocaoService() {
        return adocaoService;
    }

    @Override
    public void aoAlterarDados(String entidade, int idRegistro, String acao) {
        if ("cao".equalsIgnoreCase(entidade) || "tutor".equalsIgnoreCase(entidade) || "adocao".equalsIgnoreCase(entidade) || "devolucao".equalsIgnoreCase(entidade)) {
            carregarTabela();
        }
    }
}