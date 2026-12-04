package adocao.view;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class PrincipalView extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PrincipalView.class.getName());

    public PrincipalView() {
        initComponents();
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblUsuarioLogado = new javax.swing.JLabel();
        btnCaes = new javax.swing.JButton();
        btnTutores = new javax.swing.JButton();
        btnProntuario = new javax.swing.JButton();
        btnAdocoes = new javax.swing.JButton();
        btnFuncionarios = new javax.swing.JButton();
        btnAuditoria = new javax.swing.JButton();
        btnSair = new javax.swing.JButton();
        btnTrocarUsuario = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistema Adoção de Cães");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Sistema Adoção de Cães");

        lblUsuarioLogado.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblUsuarioLogado.setText("Usuário: ---");

        btnCaes.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnCaes.setText("Gestão de Cães");

        btnTutores.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnTutores.setText("Gestão de Tutores");

        btnProntuario.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnProntuario.setText("Atendimento Médico");

        btnAdocoes.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnAdocoes.setText("Adoções e Devoluções");

        btnFuncionarios.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnFuncionarios.setText("Funcionários e Acessos");

        btnAuditoria.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnAuditoria.setText("Histórico de Alterações");

        btnSair.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnSair.setText("Sair");

        btnTrocarUsuario.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnTrocarUsuario.setText("Trocar Usuário");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 788, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblUsuarioLogado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnTrocarUsuario, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))))
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnCaes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnTutores, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnProntuario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnAdocoes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnFuncionarios, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE)
                    .addComponent(btnAuditoria, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSair, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                .addComponent(btnCaes, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnTutores, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnProntuario, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnAdocoes, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnFuncionarios, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnAuditoria, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnSair, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                .addComponent(lblUsuarioLogado)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnTrocarUsuario)
                .addGap(20, 20, 20))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new PrincipalView().setVisible(true));
    }

    public JButton getBtnAdocoes() { return btnAdocoes; }
    public JButton getBtnAuditoria() { return btnAuditoria; }
    public JButton getBtnCaes() { return btnCaes; }
    public JButton getBtnFuncionarios() { return btnFuncionarios; }
    public JButton getBtnProntuario() { return btnProntuario; }
    public JButton getBtnSair() { return btnSair; }
    public JButton getBtnTrocarUsuario() { return btnTrocarUsuario; }
    public JButton getBtnTutores() { return btnTutores; }
    public JLabel getLblUsuarioLogado() { return lblUsuarioLogado; }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdocoes;
    private javax.swing.JButton btnAuditoria;
    private javax.swing.JButton btnCaes;
    private javax.swing.JButton btnFuncionarios;
    private javax.swing.JButton btnProntuario;
    private javax.swing.JButton btnSair;
    private javax.swing.JButton btnTrocarUsuario;
    private javax.swing.JButton btnTutores;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblUsuarioLogado;
    // End of variables declaration//GEN-END:variables
}