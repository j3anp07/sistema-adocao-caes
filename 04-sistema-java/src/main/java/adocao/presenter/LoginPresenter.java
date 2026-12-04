package adocao.presenter;

import adocao.exception.NegocioException;
import adocao.model.ContaAcesso;
import adocao.observer.AuditoriaObserver;
import adocao.service.AutenticacaoFuncionarioService;
import adocao.view.LoginView;

import javax.swing.JOptionPane;
import java.util.function.Consumer;

public class LoginPresenter {

    private final LoginView view;
    private final AutenticacaoFuncionarioService authService;
    private final AuditoriaObserver auditoriaObserver;
    private final Consumer<ContaAcesso> onLoginSucesso;

    public LoginPresenter(LoginView view,
                          AutenticacaoFuncionarioService authService,
                          AuditoriaObserver auditoriaObserver,
                          Consumer<ContaAcesso> onLoginSucesso) {
        this.view = view;
        this.authService = authService;
        this.auditoriaObserver = auditoriaObserver;
        this.onLoginSucesso = onLoginSucesso;

        this.view.setLocationRelativeTo(null);
        configurarEventos();
    }

    private void configurarEventos() {
        view.getBtnEntrar().addActionListener(e -> entrar());
        view.getBtnSair().addActionListener(e -> System.exit(0));
    }

    private void entrar() {
        String login = view.getTxtLogin().getText();
        String senha = new String(view.getTxtSenha().getPassword()); // ou view.getTxtSenha().getText() se for JTextField

        try {
            ContaAcesso contaLogada = authService.autenticar(login, senha);

            if (auditoriaObserver != null) {
                auditoriaObserver.setIdFuncionarioLogado(contaLogada.getIdFuncionario());
            }

            view.dispose();

            if (onLoginSucesso != null) {
                onLoginSucesso.accept(contaLogada);
            }

        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(view, ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Erro inesperado ao autenticar: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}