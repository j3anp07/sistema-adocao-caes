package adocao;

import adocao.mock.InMemorySeeder;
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
            InMemorySeeder seeder = new InMemorySeeder();
            iniciarFluxoLogin(seeder);
        });
    }

    private static void iniciarFluxoLogin(InMemorySeeder seeder) {
        AutenticacaoFuncionarioService authService = new AutenticacaoFuncionarioService(
                seeder.getFuncionarioDAO(),
                seeder.getContaAcessoDAO(),
                seeder.getRegistroAlteracoesDAO()
        );

        CaoService caoService = new CaoService(seeder.getCaoDAO());

        TutorService tutorService = new TutorService(
                seeder.getEnderecoDAO(),
                seeder.getPessoaDAO(),
                seeder.getTutorDAO(),
                seeder.getAvaliacaoTutorDAO()
        );

        AdocaoService adocaoService = new AdocaoService(
                seeder.getAdocaoDAO(),
                seeder.getCaoDAO(),
                seeder.getTutorDAO(),
                seeder.getDevolucaoDAO()
        );

        RegistroMedicoService registroMedicoService = new RegistroMedicoService(
                seeder.getRegistroMedicoDAO(),
                seeder.getAnexoMedicoDAO(),
                seeder.getItemEssencialDAO(),
                seeder.getCaoDAO()
        );

        AuditoriaObserver auditoriaObserver = new AuditoriaObserver(seeder.getRegistroAlteracoesDAO());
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
                    seeder.getTutorDAO(),
                    seeder.getPessoaDAO(),
                    seeder.getEnderecoDAO(),
                    seeder.getFuncionarioDAO(),
                    seeder.getContaAcessoDAO(),
                    seeder.getRegistroMedicoDAO(),
                    seeder.getRegistroAlteracoesDAO(),
                    () -> iniciarFluxoLogin(seeder)
            );
            principalView.setVisible(true);
        });

        loginView.setVisible(true);
    }
}