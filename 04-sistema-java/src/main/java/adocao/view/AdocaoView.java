package adocao.view;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class AdocaoView extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AdocaoView.class.getName());

    public AdocaoView() {
        initComponents();
        scrollPrincipal.getVerticalScrollBar().setUnitIncrement(16);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        scrollPrincipal = new javax.swing.JScrollPane();
        painelConteudo = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblPesquisar = new javax.swing.JLabel();
        txtPesquisar = new javax.swing.JTextField();
        btnPesquisar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblAdocoes = new javax.swing.JTable();
        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        lblCao = new javax.swing.JLabel();
        cbCao = new javax.swing.JComboBox<>();
        lblTutor = new javax.swing.JLabel();
        cbTutor = new javax.swing.JComboBox<>();
        lblDataInicio = new javax.swing.JLabel();
        txtDataInicio = new javax.swing.JFormattedTextField();
        lblDataInicio1 = new javax.swing.JLabel();
        txtDataAdocao = new javax.swing.JFormattedTextField();
        lblAdocao = new javax.swing.JLabel();
        cbStatus = new javax.swing.JComboBox<>();
        lblTermo = new javax.swing.JLabel();
        chkTermoAssinado = new javax.swing.JCheckBox();
        lblObservacoes = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtObservacoes = new javax.swing.JTextArea();
        lblDevolucao = new javax.swing.JLabel();
        txtMotivoDevolucao = new javax.swing.JTextField();
        lblCondicaoSaude = new javax.swing.JLabel();
        txtCondicaoSaude = new javax.swing.JTextField();
        lblObservacoesDevolucao = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtObservacoesDevolucao = new javax.swing.JTextArea();
        btnNovaAdocao = new javax.swing.JButton();
        btnSalvar = new javax.swing.JButton();
        btnConcluirAdocao = new javax.swing.JButton();
        btnRegistrarDevolucao = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Adoções e Devoluções");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Adoções e Devoluções");

        lblPesquisar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblPesquisar.setText("Pesquisar (Cão, Tutor ou Status):");

        txtPesquisar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        btnPesquisar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnPesquisar.setText("Pesquisar");

        tblAdocoes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Cão", "Tutor", "Data Início", "Data Adoção", "Status", "Responsável"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblAdocoes.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(tblAdocoes);

        lblId.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblId.setText("ID:");

        txtId.setEditable(false);
        txtId.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        lblCao.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblCao.setText("Cão:");

        cbCao.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        lblTutor.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblTutor.setText("Tutor:");

        cbTutor.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        lblDataInicio.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDataInicio.setText("Data Início:");

        txtDataInicio.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.DateFormatter(java.text.DateFormat.getDateInstance(java.text.DateFormat.SHORT))));
        txtDataInicio.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        lblDataInicio1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDataInicio1.setText("Data Adoção:");

        txtDataAdocao.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.DateFormatter(java.text.DateFormat.getDateInstance(java.text.DateFormat.SHORT))));
        txtDataAdocao.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        lblAdocao.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblAdocao.setText("Status Adoção:");

        cbStatus.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Em Andamento", "Concluída", "Cancelada" }));

        lblTermo.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblTermo.setText("Termo de Responsabilidade:");

        chkTermoAssinado.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        chkTermoAssinado.setText("Concordo");

        lblObservacoes.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblObservacoes.setText("Observações:");

        txtObservacoes.setColumns(20);
        txtObservacoes.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        txtObservacoes.setRows(3);
        jScrollPane2.setViewportView(txtObservacoes);

        lblDevolucao.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDevolucao.setText("Motivo da Devolução:");

        txtMotivoDevolucao.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        lblCondicaoSaude.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblCondicaoSaude.setText("Condição de Saúde:");

        txtCondicaoSaude.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        lblObservacoesDevolucao.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblObservacoesDevolucao.setText("Observações da Devolução:");

        txtObservacoesDevolucao.setColumns(20);
        txtObservacoesDevolucao.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        txtObservacoesDevolucao.setRows(3);
        jScrollPane3.setViewportView(txtObservacoesDevolucao);

        btnNovaAdocao.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnNovaAdocao.setText("Nova Adoção");

        btnSalvar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnSalvar.setText("Salvar");

        btnConcluirAdocao.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnConcluirAdocao.setText("Concluir Adoção");

        btnRegistrarDevolucao.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnRegistrarDevolucao.setText("Registrar Devolução");

        btnCancelar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnCancelar.setText("Cancelar");

        javax.swing.GroupLayout painelConteudoLayout = new javax.swing.GroupLayout(painelConteudo);
        painelConteudo.setLayout(painelConteudoLayout);
        painelConteudoLayout.setHorizontalGroup(
            painelConteudoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(painelConteudoLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(painelConteudoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1)
                    .addComponent(jScrollPane2)
                    .addComponent(jScrollPane3)
                    .addComponent(txtMotivoDevolucao)
                    .addComponent(txtCondicaoSaude)
                    .addGroup(painelConteudoLayout.createSequentialGroup()
                        .addComponent(txtPesquisar, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnPesquisar))
                    .addGroup(painelConteudoLayout.createSequentialGroup()
                        .addComponent(lblId)
                        .addGap(18, 18, 18)
                        .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblCao)
                        .addGap(18, 18, 18)
                        .addComponent(cbCao, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(lblTutor)
                        .addGap(18, 18, 18)
                        .addComponent(cbTutor, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(painelConteudoLayout.createSequentialGroup()
                        .addComponent(lblDataInicio)
                        .addGap(18, 18, 18)
                        .addComponent(txtDataInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(24, 24, 24)
                        .addComponent(lblDataInicio1)
                        .addGap(18, 18, 18)
                        .addComponent(txtDataAdocao, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(24, 24, 24)
                        .addComponent(lblAdocao)
                        .addGap(18, 18, 18)
                        .addComponent(cbStatus, 0, 220, Short.MAX_VALUE))
                    .addGroup(painelConteudoLayout.createSequentialGroup()
                        .addGroup(painelConteudoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPesquisar)
                            .addGroup(painelConteudoLayout.createSequentialGroup()
                                .addComponent(lblTermo)
                                .addGap(18, 18, 18)
                                .addComponent(chkTermoAssinado))
                            .addComponent(lblObservacoes)
                            .addComponent(lblDevolucao)
                            .addComponent(lblCondicaoSaude)
                            .addComponent(lblObservacoesDevolucao)
                            .addGroup(painelConteudoLayout.createSequentialGroup()
                                .addComponent(btnNovaAdocao)
                                .addGap(18, 18, 18)
                                .addComponent(btnSalvar)
                                .addGap(18, 18, 18)
                                .addComponent(btnConcluirAdocao)
                                .addGap(18, 18, 18)
                                .addComponent(btnRegistrarDevolucao)
                                .addGap(18, 18, 18)
                                .addComponent(btnCancelar)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(25, 25, 25))
        );
        painelConteudoLayout.setVerticalGroup(
            painelConteudoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(painelConteudoLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblTitulo)
                .addGap(18, 18, 18)
                .addComponent(lblPesquisar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(painelConteudoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPesquisar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPesquisar))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addGroup(painelConteudoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblId)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCao)
                    .addComponent(cbCao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTutor)
                    .addComponent(cbTutor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(painelConteudoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDataInicio)
                    .addComponent(txtDataInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDataInicio1)
                    .addComponent(txtDataAdocao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblAdocao)
                    .addComponent(cbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(painelConteudoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTermo)
                    .addComponent(chkTermoAssinado))
                .addGap(18, 18, 18)
                .addComponent(lblObservacoes)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(lblDevolucao)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtMotivoDevolucao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblCondicaoSaude)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtCondicaoSaude, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblObservacoesDevolucao)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addGroup(painelConteudoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNovaAdocao)
                    .addComponent(btnSalvar)
                    .addComponent(btnConcluirAdocao)
                    .addComponent(btnRegistrarDevolucao)
                    .addComponent(btnCancelar))
                .addContainerGap(40, Short.MAX_VALUE))
        );

        scrollPrincipal.setViewportView(painelConteudo);

        getContentPane().add(scrollPrincipal, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new AdocaoView().setVisible(true));
    }

    public JButton getBtnCancelar() { return btnCancelar; }
    public JButton getBtnConcluirAdocao() { return btnConcluirAdocao; }
    public JButton getBtnNovaAdocao() { return btnNovaAdocao; }
    public JButton getBtnPesquisar() { return btnPesquisar; }
    public JButton getBtnRegistrarDevolucao() { return btnRegistrarDevolucao; }
    public JButton getBtnSalvar() { return btnSalvar; }
    public JComboBox<Object> getCbCao() { return cbCao; }
    public JComboBox<String> getCbStatus() { return cbStatus; }
    public JComboBox<Object> getCbTutor() { return cbTutor; }
    public JCheckBox getChkTermoAssinado() { return chkTermoAssinado; }
    public JTable getTblAdocoes() { return tblAdocoes; }
    public JTextField getTxtCondicaoSaude() { return txtCondicaoSaude; }
    public JFormattedTextField getTxtDataAdocao() { return txtDataAdocao; }
    public JFormattedTextField getTxtDataInicio() { return txtDataInicio; }
    public JTextField getTxtId() { return txtId; }
    public JTextField getTxtMotivoDevolucao() { return txtMotivoDevolucao; }
    public JTextArea getTxtObservacoes() { return txtObservacoes; }
    public JTextArea getTxtObservacoesDevolucao() { return txtObservacoesDevolucao; }
    public JTextField getTxtPesquisar() { return txtPesquisar; }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnConcluirAdocao;
    private javax.swing.JButton btnNovaAdocao;
    private javax.swing.JButton btnPesquisar;
    private javax.swing.JButton btnRegistrarDevolucao;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JComboBox<Object> cbCao;
    private javax.swing.JComboBox<String> cbStatus;
    private javax.swing.JComboBox<Object> cbTutor;
    private javax.swing.JCheckBox chkTermoAssinado;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblAdocao;
    private javax.swing.JLabel lblCao;
    private javax.swing.JLabel lblCondicaoSaude;
    private javax.swing.JLabel lblDataInicio;
    private javax.swing.JLabel lblDataInicio1;
    private javax.swing.JLabel lblDevolucao;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblObservacoes;
    private javax.swing.JLabel lblObservacoesDevolucao;
    private javax.swing.JLabel lblPesquisar;
    private javax.swing.JLabel lblTermo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTutor;
    private javax.swing.JPanel painelConteudo;
    private javax.swing.JScrollPane scrollPrincipal;
    private javax.swing.JTable tblAdocoes;
    private javax.swing.JTextField txtCondicaoSaude;
    private javax.swing.JFormattedTextField txtDataAdocao;
    private javax.swing.JFormattedTextField txtDataInicio;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtMotivoDevolucao;
    private javax.swing.JTextArea txtObservacoes;
    private javax.swing.JTextArea txtObservacoesDevolucao;
    private javax.swing.JTextField txtPesquisar;
    // End of variables declaration//GEN-END:variables
}