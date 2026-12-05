package adocao;

import adocao.dao.*;
import adocao.dao.jdbc.*;
import adocao.observer.AuditoriaObserver;
import adocao.presenter.LoginPresenter;
import adocao.presenter.PrincipalPresenter;
import adocao.service.*;
import adocao.view.LoginView;
import adocao.view.PrincipalView;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            iniciarFluxoLogin();
        });
    }

    private static void iniciarFluxoLogin() {
        EnderecoDAO enderecoDAO = new EnderecoJdbcDAO();
        PessoaDAO pessoaDAO = new PessoaJdbcDAO();
        FuncionarioDAO funcionarioDAO = new FuncionarioJdbcDAO();
        ContaAcessoDAO contaAcessoDAO = new ContaAcessoJdbcDAO();
        TutorDAO tutorDAO = new TutorJdbcDAO();
        AvaliacaoTutorDAO avaliacaoTutorDAO = new AvaliacaoTutorJdbcDAO();
        CaoDAO caoDAO = new CaoJdbcDAO();
        AdocaoDAO adocaoDAO = new AdocaoJdbcDAO();
        DevolucaoDAO devolucaoDAO = new DevolucaoJdbcDAO();
        ItemEssencialDAO itemEssencialDAO = new ItemEssencialJdbcDAO();
        RegistroMedicoDAO registroMedicoDAO = new RegistroMedicoJdbcDAO();
        AnexoMedicoDAO anexoMedicoDAO = new AnexoMedicoJdbcDAO();
        RegistroAlteracoesDAO registroAlteracoesDAO = new RegistroAlteracoesJdbcDAO();

        AutenticacaoFuncionarioService authService = new AutenticacaoFuncionarioService(
                funcionarioDAO,
                contaAcessoDAO,
                registroAlteracoesDAO
        );

        CaoService caoService = new CaoService(caoDAO);

        TutorService tutorService = new TutorService(
                enderecoDAO,
                pessoaDAO,
                tutorDAO,
                avaliacaoTutorDAO
        );

        AdocaoService adocaoService = new AdocaoService(adocaoDAO, caoDAO, tutorDAO, devolucaoDAO, funcionarioDAO);

        RegistroMedicoService registroMedicoService = new RegistroMedicoService(
                registroMedicoDAO,
                anexoMedicoDAO,
                itemEssencialDAO,
                caoDAO
        );

        AuditoriaObserver auditoriaObserver = new AuditoriaObserver(registroAlteracoesDAO);
        adocaoService.adicionarObserver(auditoriaObserver);

        LoginView loginView = new LoginView();
        new LoginPresenter(loginView, authService, auditoriaObserver, contaLogada -> {
            PrincipalView principalView = new PrincipalView();
            new PrincipalPresenter(
                    principalView,
                    contaLogada,
                    caoService,
                    tutorService,
                    adocaoService,
                    registroMedicoService,
                    authService,
                    tutorDAO,
                    pessoaDAO,
                    enderecoDAO,
                    funcionarioDAO,
                    contaAcessoDAO,
                    registroMedicoDAO,
                    registroAlteracoesDAO,
                    Main::iniciarFluxoLogin
            );
            principalView.setVisible(true);
        });

        loginView.setVisible(true);
    }
}