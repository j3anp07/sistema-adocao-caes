package adocao.service;

import adocao.dao.ContaAcessoDAO;
import adocao.dao.FuncionarioDAO;
import adocao.dao.RegistroAlteracoesDAO;
import adocao.exception.NegocioException;
import adocao.model.ContaAcesso;
import adocao.model.Funcionario;
import adocao.model.RegistroAlteracoes;

import java.time.LocalDateTime;
import java.util.List;

public class AutenticacaoFuncionarioService {

    private final FuncionarioDAO funcionarioDAO;
    private final ContaAcessoDAO contaAcessoDAO;
    private final RegistroAlteracoesDAO registroAlteracoesDAO;

    public AutenticacaoFuncionarioService(FuncionarioDAO funcionarioDAO,
                                          ContaAcessoDAO contaAcessoDAO,
                                          RegistroAlteracoesDAO registroAlteracoesDAO) {
        this.funcionarioDAO = funcionarioDAO;
        this.contaAcessoDAO = contaAcessoDAO;
        this.registroAlteracoesDAO = registroAlteracoesDAO;
    }

    public ContaAcesso autenticar(String login, String senha) {
        if (login == null || login.trim().isEmpty() || senha == null || senha.trim().isEmpty()) {
            throw new NegocioException("Login e senha são obrigatórios.");
        }

        ContaAcesso conta = contaAcessoDAO.buscarPorLogin(login.trim());
        if (conta == null) {
            throw new NegocioException("Usuário ou senha inválidos.");
        }

        if (!"S".equalsIgnoreCase(conta.getAtivo())) {
            throw new NegocioException("Esta conta de acesso está inativa.");
        }

        if (conta.getDataFimBloqueio() != null && conta.getDataFimBloqueio().isAfter(LocalDateTime.now())) {
            throw new NegocioException("Conta temporariamente bloqueada até " + conta.getDataFimBloqueio() + ".");
        }

        if (!senha.equals(conta.getSenhaHash())) {
            int tentativas = conta.getTentativasFalhas() + 1;
            conta.setTentativasFalhas(tentativas);

            if (tentativas >= 3) {
                conta.setDataFimBloqueio(LocalDateTime.now().plusMinutes(15));
            }
            contaAcessoDAO.atualizar(conta);
            throw new NegocioException("Usuário ou senha inválidos.");
        }

        // Login bem-sucedido: zera tentativas falhas
        conta.setTentativasFalhas(0);
        conta.setDataFimBloqueio(null);
        contaAcessoDAO.atualizar(conta);

        return conta;
    }

    public Funcionario cadastrarFuncionario(Funcionario funcionario) {
        if (funcionario == null || funcionario.getIdPessoa() <= 0) {
            throw new NegocioException("A pessoa vinculada ao funcionário é obrigatória.");
        }
        if (funcionario.getCargo() == null || funcionario.getCargo().trim().isEmpty()) {
            throw new NegocioException("O cargo do funcionário é obrigatório.");
        }
        if (funcionario.getAtivo() == null || funcionario.getAtivo().trim().isEmpty()) {
            funcionario.setAtivo("S");
        }
        return funcionarioDAO.salvar(funcionario);
    }

    public void registrarAuditoria(Integer idFuncionario,
                                   String tabelaAlterada,
                                   int idRegistro,
                                   String campoAlterado,
                                   String valorAnterior,
                                   String valorNovo,
                                   String motivo) {
        RegistroAlteracoes alteracao = new RegistroAlteracoes();
        alteracao.setIdFuncionario(idFuncionario);
        alteracao.setDataAlteracao(LocalDateTime.now());
        alteracao.setTabelaAlterada(tabelaAlterada);
        alteracao.setIdRegistro(idRegistro);
        alteracao.setCampoAlterado(campoAlterado);
        alteracao.setValorAnterior(valorAnterior);
        alteracao.setValorNovo(valorNovo);
        alteracao.setMotivo(motivo);

        registroAlteracoesDAO.salvar(alteracao);
    }

    public List<Funcionario> listarFuncionariosAtivos() {
        return funcionarioDAO.listarAtivos();
    }
}