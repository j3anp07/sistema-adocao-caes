package adocao.presenter;

import adocao.dao.ContaAcessoDAO;
import adocao.dao.EnderecoDAO;
import adocao.dao.FuncionarioDAO;
import adocao.dao.PessoaDAO;
import adocao.dao.RegistroAlteracoesDAO;
import adocao.dao.RegistroMedicoDAO;
import adocao.dao.TutorDAO;
import adocao.model.ContaAcesso;
import adocao.model.Funcionario;
import adocao.service.AdocaoService;
import adocao.service.AutenticacaoFuncionarioService;
import adocao.service.CaoService;
import adocao.service.RegistroMedicoService;
import adocao.service.TutorService;
import adocao.view.AdocaoView;
import adocao.view.AuditoriaView;
import adocao.view.CaoView;
import adocao.view.FuncionarioAuditoriaView;
import adocao.view.PrincipalView;
import adocao.view.RegistroMedicoView;
import adocao.view.TutorView;

import javax.swing.JOptionPane;

public class PrincipalPresenter {

    private final PrincipalView view;
    private final ContaAcesso contaLogada;

    private final CaoService caoService;
    private final TutorService tutorService;
    private final AdocaoService adocaoService;
    private final RegistroMedicoService registroMedicoService;
    private final AutenticacaoFuncionarioService authService;

    private final TutorDAO tutorDAO;
    private final PessoaDAO pessoaDAO;
    private final EnderecoDAO enderecoDAO;
    private final FuncionarioDAO funcionarioDAO;
    private final ContaAcessoDAO contaAcessoDAO;
    private final RegistroMedicoDAO registroMedicoDAO;
    private final RegistroAlteracoesDAO registroAlteracoesDAO;

    private final Runnable onTrocarUsuario;

    public PrincipalPresenter(PrincipalView view,
                              ContaAcesso contaLogada,
                              CaoService caoService,
                              TutorService tutorService,
                              AdocaoService adocaoService,
                              RegistroMedicoService registroMedicoService,
                              AutenticacaoFuncionarioService authService,
                              TutorDAO tutorDAO,
                              PessoaDAO pessoaDAO,
                              EnderecoDAO enderecoDAO,
                              FuncionarioDAO funcionarioDAO,
                              ContaAcessoDAO contaAcessoDAO,
                              RegistroMedicoDAO registroMedicoDAO,
                              RegistroAlteracoesDAO registroAlteracoesDAO,
                              Runnable onTrocarUsuario) {
        this.view = view;
        this.contaLogada = contaLogada;
        this.caoService = caoService;
        this.tutorService = tutorService;
        this.adocaoService = adocaoService;
        this.registroMedicoService = registroMedicoService;
        this.authService = authService;
        this.tutorDAO = tutorDAO;
        this.pessoaDAO = pessoaDAO;
        this.enderecoDAO = enderecoDAO;
        this.funcionarioDAO = funcionarioDAO;
        this.contaAcessoDAO = contaAcessoDAO;
        this.registroMedicoDAO = registroMedicoDAO;
        this.registroAlteracoesDAO = registroAlteracoesDAO;
        this.onTrocarUsuario = onTrocarUsuario;

        this.view.setLocationRelativeTo(null);
        if (contaLogada != null) {
            this.view.getLblUsuarioLogado().setText("Usuário: " + contaLogada.getLogin());
        }

        configurarEventos();
    }

    private boolean isGerenteOuAdmin() {
        if (contaLogada == null) return false;
        Funcionario f = funcionarioDAO.buscarPorId(contaLogada.getIdFuncionario());
        if (f == null || f.getCargo() == null) return false;
        String cargo = f.getCargo().toLowerCase();
        return cargo.contains("gerente") || cargo.contains("admin");
    }

    private void configurarEventos() {
        view.getBtnCaes().addActionListener(e -> {
            CaoView caoView = new CaoView();
            new CaoPresenter(caoView, caoService);
            caoView.setVisible(true);
        });

        view.getBtnTutores().addActionListener(e -> {
            TutorView tutorView = new TutorView();
            int idFunc = (contaLogada != null) ? contaLogada.getIdFuncionario() : 1;
            new TutorPresenter(tutorView, tutorService, tutorDAO, pessoaDAO, enderecoDAO, idFunc);
            tutorView.setVisible(true);
        });

        view.getBtnAdocoes().addActionListener(e -> {
            AdocaoView adocaoView = new AdocaoView();
            new AdocaoPresenter(adocaoView, adocaoService, caoService, tutorService, pessoaDAO, funcionarioDAO, contaLogada);
            adocaoView.setVisible(true);
        });

        view.getBtnProntuario().addActionListener(e -> {
            RegistroMedicoView medView = new RegistroMedicoView();
            new RegistroMedicoPresenter(
                    medView,
                    registroMedicoService,
                    registroMedicoDAO,
                    caoService,
                    funcionarioDAO,
                    pessoaDAO,
                    contaLogada
            );
            medView.setVisible(true);
        });

        view.getBtnFuncionarios().addActionListener(e -> {
            if (!isGerenteOuAdmin()) {
                JOptionPane.showMessageDialog(view, "Acesso restrito ao perfil de Gerente / Administrador (RF2).", "Acesso Negado", JOptionPane.WARNING_MESSAGE);
                return;
            }
            FuncionarioAuditoriaView funcView = new FuncionarioAuditoriaView();
            new FuncionarioAuditoriaPresenter(
                    funcView,
                    authService,
                    funcionarioDAO,
                    contaAcessoDAO,
                    pessoaDAO,
                    enderecoDAO,
                    contaLogada
            );
            funcView.setVisible(true);
        });

        view.getBtnAuditoria().addActionListener(e -> {
            if (!isGerenteOuAdmin()) {
                JOptionPane.showMessageDialog(view, "Acesso restrito ao perfil de Gerente / Administrador (RNF4).", "Acesso Negado", JOptionPane.WARNING_MESSAGE);
                return;
            }
            AuditoriaView audView = new AuditoriaView();
            new AuditoriaPresenter(
                    audView,
                    registroAlteracoesDAO,
                    funcionarioDAO,
                    pessoaDAO
            );
            audView.setVisible(true);
        });

        view.getBtnTrocarUsuario().addActionListener(e -> {
            view.dispose();
            if (onTrocarUsuario != null) {
                onTrocarUsuario.run();
            }
        });

        view.getBtnSair().addActionListener(e -> System.exit(0));
    }

    public ContaAcesso getContaLogada() {
        return contaLogada;
    }

    public PrincipalView getView() {
        return view;
    }
}