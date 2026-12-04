package adocao.mock;


import adocao.dao.*;
import adocao.model.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class InMemorySeeder {

    private final List<Endereco> enderecos = new ArrayList<>();
    private final List<Pessoa> pessoas = new ArrayList<>();
    private final List<Funcionario> funcionarios = new ArrayList<>();
    private final List<ContaAcesso> contas = new ArrayList<>();
    private final List<Tutor> tutores = new ArrayList<>();
    private final List<AvaliacaoTutor> avaliacoes = new ArrayList<>();
    private final List<Cao> caes = new ArrayList<>();
    private final List<Adocao> adocoes = new ArrayList<>();
    private final List<Devolucao> devolucoes = new ArrayList<>();
    private final List<RegistroMedico> registrosMedicos = new ArrayList<>();
    private final List<AnexoMedico> anexosMedicos = new ArrayList<>();
    private final List<ItemEssencial> itensEssenciais = new ArrayList<>();
    private final List<RegistroAlteracoes> alteracoes = new ArrayList<>();

    private int seqEndereco = 1;
    private int seqPessoa = 1;
    private int seqFuncionario = 1;
    private int seqConta = 1;
    private int seqTutor = 1;
    private int seqAvaliacao = 1;
    private int seqCao = 1;
    private int seqAdocao = 1;
    private int seqDevolucao = 1;
    private int seqRegistroMedico = 1;
    private int seqAnexo = 1;
    private int seqItem = 1;
    private int seqAlteracao = 1;

    private final EnderecoDAO enderecoDAO;
    private final PessoaDAO pessoaDAO;
    private final FuncionarioDAO funcionarioDAO;
    private final ContaAcessoDAO contaAcessoDAO;
    private final TutorDAO tutorDAO;
    private final AvaliacaoTutorDAO avaliacaoTutorDAO;
    private final CaoDAO caoDAO;
    private final AdocaoDAO adocaoDAO;
    private final DevolucaoDAO devolucaoDAO;
    private final RegistroMedicoDAO registroMedicoDAO;
    private final AnexoMedicoDAO anexoMedicoDAO;
    private final ItemEssencialDAO itemEssencialDAO;
    private final RegistroAlteracoesDAO registroAlteracoesDAO;

    public InMemorySeeder() {
        this.enderecoDAO = criarEnderecoDAO();
        this.pessoaDAO = criarPessoaDAO();
        this.funcionarioDAO = criarFuncionarioDAO();
        this.contaAcessoDAO = criarContaAcessoDAO();
        this.tutorDAO = criarTutorDAO();
        this.avaliacaoTutorDAO = criarAvaliacaoTutorDAO();
        this.caoDAO = criarCaoDAO();
        this.adocaoDAO = criarAdocaoDAO();
        this.devolucaoDAO = criarDevolucaoDAO();
        this.registroMedicoDAO = criarRegistroMedicoDAO();
        this.anexoMedicoDAO = criarAnexoMedicoDAO();
        this.itemEssencialDAO = criarItemEssencialDAO();
        this.registroAlteracoesDAO = criarRegistroAlteracoesDAO();

        popularDadosIniciais();
    }

    private void popularDadosIniciais() {
        // 1. Endereços
        Endereco e1 = enderecoDAO.salvar(new Endereco(0, "Rua Principal", "100", "Centro", "Alegre", "ES", "29500-000", "Casa"));
        Endereco e2 = enderecoDAO.salvar(new Endereco(0, "Av. Jerônimo Monteiro", "250", "Guararema", "Alegre", "ES", "29500-000", "Apto 202"));
        Endereco e3 = enderecoDAO.salvar(new Endereco(0, "Rua das Flores", "45", "Vila Alta", "Alegre", "ES", "29500-000", "Casa com quintal"));

        // 2. Funcionários e Contas de Acesso (senha em texto puro conforme AutenticacaoFuncionarioService)
        Pessoa pAdmin = pessoaDAO.salvar(new Pessoa(0, "Administrador Sistema", "111.111.111-11", LocalDate.of(1990, 5, 10), "(28) 99999-1111", "admin@abrigo.org", e1.getIdEndereco()));
        Funcionario fAdmin = funcionarioDAO.salvar(new Funcionario(0, pAdmin.getIdPessoa(), "Administrador", null, LocalDate.of(2024, 1, 10), "S", null, null));
        contaAcessoDAO.salvar(new ContaAcesso(0, fAdmin.getIdFuncionario(), "admin", "123", "S", 0, null));

        Pessoa pVet = pessoaDAO.salvar(new Pessoa(0, "Dra. Ana Paula", "222.222.222-22", LocalDate.of(1992, 8, 20), "(28) 99999-2222", "ana.vet@abrigo.org", e1.getIdEndereco()));
        Funcionario fVet = funcionarioDAO.salvar(new Funcionario(0, pVet.getIdPessoa(), "Veterinário", "CRMV-ES 1234", LocalDate.of(2024, 2, 1), "S", null, null));
        contaAcessoDAO.salvar(new ContaAcesso(0, fVet.getIdFuncionario(), "vet.ana", "123", "S", 0, null));

        // 3. Tutores
        Pessoa pTutor1 = pessoaDAO.salvar(new Pessoa(0, "Carlos Eduardo Silva", "333.333.333-33", LocalDate.of(1988, 3, 15), "(28) 99999-3333", "carlos@email.com", e3.getIdEndereco()));
        Tutor t1 = tutorDAO.salvar(new Tutor(0, pTutor1.getIdPessoa(), "Engenheiro", 4500.0, "Casa com quintal", "Apto", "Já teve cães anteriormente", "S", null, null));
        avaliacaoTutorDAO.salvar(new AvaliacaoTutor(0, t1.getIdTutor(), fAdmin.getIdFuncionario(), "Apto", LocalDate.now().minusDays(10), "Ambiente amplo e cercado."));

        Pessoa pTutor2 = pessoaDAO.salvar(new Pessoa(0, "Mariana Costa", "444.444.444-44", LocalDate.of(1995, 11, 2), "(28) 99999-4444", "mariana@email.com", e2.getIdEndereco()));
        tutorDAO.salvar(new Tutor(0, pTutor2.getIdPessoa(), "Professora", 2800.0, "Apartamento", "Pendente", "Primeiro pet", "S", null, null));

        // 4. Cães
        Cao c1 = caoDAO.salvar(new Cao(0, "Thor", "Labrador", "M", 3, "Grande", "Saudável", LocalDate.now().minusDays(30), "Resgate", "Disponível", 28.5, "S", "S", null, null, "Dourada", "Dócil e brincalhão"));
        Cao c2 = caoDAO.salvar(new Cao(0, "Mel", "SRD", "F", 2, "Pequeno", "Saudável", LocalDate.now().minusDays(15), "Abandono", "Disponível", 8.2, "S", "S", null, null, "Caramelo", "Calma e carinhosa"));
        Cao c3 = caoDAO.salvar(new Cao(0, "Bidu", "Poodle", "M", 4, "Pequeno", "Saudável", LocalDate.now().minusDays(45), "Entrega voluntária", "Adotado", 6.5, "S", "S", null, null, "Branca", "Alegre"));

        // 5. Adoção ativa (para testar devolução)
        adocaoDAO.salvar(new Adocao(0, c3.getIdCao(), t1.getIdTutor(), fAdmin.getIdFuncionario(), LocalDate.now().minusDays(5), "S", LocalDate.now().minusDays(5), "Concluída", "Adoção realizada sem intercorrências.", null));

        // 6. Itens Essenciais e Registro Médico inicial
        ItemEssencial vacinaV10 = itemEssencialDAO.salvar(new ItemEssencial(0, "Vacina V10 Importada", "Vacina", "S"));
        itemEssencialDAO.salvar(new ItemEssencial(0, "Vacina Antirrábica", "Vacina", "S"));
        itemEssencialDAO.salvar(new ItemEssencial(0, "Vermífugo Drontal Plus", "Medicamento", "S"));

        registroMedicoDAO.salvar(new RegistroMedico(0, c1.getIdCao(), fVet.getIdFuncionario(), "Vacinação", LocalDate.now().minusDays(20), "Aplicação de reforço anual V10.", "Nenhum", vacinaV10.getIdItem(), "LOTE-2026A", LocalDate.now().plusYears(1), null));
    }

    // ==================== IMPLEMENTAÇÕES DOS DAOS EM MEMÓRIA ====================

    private EnderecoDAO criarEnderecoDAO() {
        return new EnderecoDAO() {
            @Override public Endereco salvar(Endereco e) {
                e.setIdEndereco(seqEndereco++);
                enderecos.add(e);
                return e;
            }
            @Override public void atualizar(Endereco e) {
                for (int i = 0; i < enderecos.size(); i++) {
                    if (enderecos.get(i).getIdEndereco() == e.getIdEndereco()) {
                        enderecos.set(i, e);
                        return;
                    }
                }
            }
            @Override public void remover(int id) { enderecos.removeIf(e -> e.getIdEndereco() == id); }
            @Override public Endereco buscarPorId(int id) {
                return enderecos.stream().filter(e -> e.getIdEndereco() == id).findFirst().orElse(null);
            }
            @Override public List<Endereco> listarTodos() { return new ArrayList<>(enderecos); }
        };
    }

    private PessoaDAO criarPessoaDAO() {
        return new PessoaDAO() {
            @Override public Pessoa salvar(Pessoa p) {
                p.setIdPessoa(seqPessoa++);
                pessoas.add(p);
                return p;
            }
            @Override public void atualizar(Pessoa p) {
                for (int i = 0; i < pessoas.size(); i++) {
                    if (pessoas.get(i).getIdPessoa() == p.getIdPessoa()) {
                        pessoas.set(i, p);
                        return;
                    }
                }
            }
            @Override public void remover(int id) { pessoas.removeIf(p -> p.getIdPessoa() == id); }
            @Override public Pessoa buscarPorId(int id) {
                return pessoas.stream().filter(p -> p.getIdPessoa() == id).findFirst().orElse(null);
            }
            @Override public List<Pessoa> listarTodos() { return new ArrayList<>(pessoas); }
            @Override public Pessoa buscarPorCpf(String cpf) {
                if (cpf == null) return null;
                String limpo = cpf.replaceAll("\\D", "");
                return pessoas.stream()
                        .filter(p -> p.getCpf() != null && p.getCpf().replaceAll("\\D", "").equals(limpo))
                        .findFirst().orElse(null);
            }
        };
    }

    private FuncionarioDAO criarFuncionarioDAO() {
        return new FuncionarioDAO() {
            @Override public Funcionario salvar(Funcionario f) {
                f.setIdFuncionario(seqFuncionario++);
                funcionarios.add(f);
                return f;
            }
            @Override public void atualizar(Funcionario f) {
                for (int i = 0; i < funcionarios.size(); i++) {
                    if (funcionarios.get(i).getIdFuncionario() == f.getIdFuncionario()) {
                        funcionarios.set(i, f);
                        return;
                    }
                }
            }
            @Override public void remover(int id) { funcionarios.removeIf(f -> f.getIdFuncionario() == id); }
            @Override public Funcionario buscarPorId(int id) {
                return funcionarios.stream().filter(f -> f.getIdFuncionario() == id).findFirst().orElse(null);
            }
            @Override public List<Funcionario> listarTodos() { return new ArrayList<>(funcionarios); }
            @Override public Funcionario buscarPorIdPessoa(int idPessoa) {
                return funcionarios.stream().filter(f -> f.getIdPessoa() == idPessoa).findFirst().orElse(null);
            }
            @Override public List<Funcionario> listarAtivos() {
                return funcionarios.stream().filter(f -> "S".equalsIgnoreCase(f.getAtivo())).collect(Collectors.toList());
            }
        };
    }

    private ContaAcessoDAO criarContaAcessoDAO() {
        return new ContaAcessoDAO() {
            @Override public ContaAcesso salvar(ContaAcesso c) {
                c.setIdConta(seqConta++);
                contas.add(c);
                return c;
            }
            @Override public void atualizar(ContaAcesso c) {
                for (int i = 0; i < contas.size(); i++) {
                    if (contas.get(i).getIdConta() == c.getIdConta()) {
                        contas.set(i, c);
                        return;
                    }
                }
            }
            @Override public void remover(int id) { contas.removeIf(c -> c.getIdConta() == id); }
            @Override public ContaAcesso buscarPorId(int id) {
                return contas.stream().filter(c -> c.getIdConta() == id).findFirst().orElse(null);
            }
            @Override public List<ContaAcesso> listarTodos() { return new ArrayList<>(contas); }
            @Override public ContaAcesso buscarPorLogin(String login) {
                return contas.stream().filter(c -> c.getLogin().equalsIgnoreCase(login)).findFirst().orElse(null);
            }
            @Override public ContaAcesso buscarPorIdFuncionario(int idFuncionario) {
                return contas.stream().filter(c -> c.getIdFuncionario() == idFuncionario).findFirst().orElse(null);
            }
        };
    }

    private TutorDAO criarTutorDAO() {
        return new TutorDAO() {
            @Override public Tutor salvar(Tutor t) {
                t.setIdTutor(seqTutor++);
                tutores.add(t);
                return t;
            }
            @Override public void atualizar(Tutor t) {
                for (int i = 0; i < tutores.size(); i++) {
                    if (tutores.get(i).getIdTutor() == t.getIdTutor()) {
                        tutores.set(i, t);
                        return;
                    }
                }
            }
            @Override public void remover(int id) { tutores.removeIf(t -> t.getIdTutor() == id); }
            @Override public Tutor buscarPorId(int id) {
                return tutores.stream().filter(t -> t.getIdTutor() == id).findFirst().orElse(null);
            }
            @Override public List<Tutor> listarTodos() { return new ArrayList<>(tutores); }
            @Override public Tutor buscarPorIdPessoa(int idPessoa) {
                return tutores.stream().filter(t -> t.getIdPessoa() == idPessoa).findFirst().orElse(null);
            }
            @Override public List<Tutor> listarPorStatusAptidao(String statusAptidao) {
                return tutores.stream()
                        .filter(t -> statusAptidao.equalsIgnoreCase(t.getStatusAptidao()))
                        .collect(Collectors.toList());
            }
        };
    }

    private AvaliacaoTutorDAO criarAvaliacaoTutorDAO() {
        return new AvaliacaoTutorDAO() {
            @Override public AvaliacaoTutor salvar(AvaliacaoTutor a) {
                a.setIdAvaliacao(seqAvaliacao++);
                avaliacoes.add(a);
                return a;
            }
            @Override public void atualizar(AvaliacaoTutor a) {
                for (int i = 0; i < avaliacoes.size(); i++) {
                    if (avaliacoes.get(i).getIdAvaliacao() == a.getIdAvaliacao()) {
                        avaliacoes.set(i, a);
                        return;
                    }
                }
            }
            @Override public void remover(int id) { avaliacoes.removeIf(a -> a.getIdAvaliacao() == id); }
            @Override public AvaliacaoTutor buscarPorId(int id) {
                return avaliacoes.stream().filter(a -> a.getIdAvaliacao() == id).findFirst().orElse(null);
            }
            @Override public List<AvaliacaoTutor> listarTodos() { return new ArrayList<>(avaliacoes); }
            @Override public List<AvaliacaoTutor> listarPorTutor(int idTutor) {
                return avaliacoes.stream().filter(a -> a.getIdTutor() == idTutor).collect(Collectors.toList());
            }
        };
    }

    private CaoDAO criarCaoDAO() {
        return new CaoDAO() {
            @Override public Cao salvar(Cao c) {
                c.setIdCao(seqCao++);
                caes.add(c);
                return c;
            }
            @Override public void atualizar(Cao c) {
                for (int i = 0; i < caes.size(); i++) {
                    if (caes.get(i).getIdCao() == c.getIdCao()) {
                        caes.set(i, c);
                        return;
                    }
                }
            }
            @Override public void remover(int id) { caes.removeIf(c -> c.getIdCao() == id); }
            @Override public Cao buscarPorId(int id) {
                return caes.stream().filter(c -> c.getIdCao() == id).findFirst().orElse(null);
            }
            @Override public List<Cao> listarTodos() { return new ArrayList<>(caes); }
            @Override public List<Cao> listarPorStatusAdocao(String statusAdocao) {
                return caes.stream()
                        .filter(c -> statusAdocao.equalsIgnoreCase(c.getStatusAdocao()) && "S".equalsIgnoreCase(c.getAtivo()))
                        .collect(Collectors.toList());
            }
            @Override public List<Cao> buscarPorNomeOuRaca(String termo) {
                String t = termo.toLowerCase();
                return caes.stream()
                        .filter(c -> (c.getNome() != null && c.getNome().toLowerCase().contains(t))
                                  || (c.getRaca() != null && c.getRaca().toLowerCase().contains(t)))
                        .collect(Collectors.toList());
            }
        };
    }

    private AdocaoDAO criarAdocaoDAO() {
        return new AdocaoDAO() {
            @Override public Adocao salvar(Adocao a) {
                a.setIdAdocao(seqAdocao++);
                adocoes.add(a);
                return a;
            }
            @Override public void atualizar(Adocao a) {
                for (int i = 0; i < adocoes.size(); i++) {
                    if (adocoes.get(i).getIdAdocao() == a.getIdAdocao()) {
                        adocoes.set(i, a);
                        return;
                    }
                }
            }
            @Override public void remover(int id) { adocoes.removeIf(a -> a.getIdAdocao() == id); }
            @Override public Adocao buscarPorId(int id) {
                return adocoes.stream().filter(a -> a.getIdAdocao() == id).findFirst().orElse(null);
            }
            @Override public List<Adocao> listarTodos() { return new ArrayList<>(adocoes); }
            @Override public List<Adocao> listarPorTutor(int idTutor) {
                return adocoes.stream().filter(a -> a.getIdTutor() == idTutor).collect(Collectors.toList());
            }
            @Override public List<Adocao> listarPorCao(int idCao) {
                return adocoes.stream().filter(a -> a.getIdCao() == idCao).collect(Collectors.toList());
            }
            @Override public boolean existeAdocaoAtivaParaCao(int idCao) {
            return adocoes.stream()
            .anyMatch(a -> a.getIdCao() == idCao
                    && !"Devolvida".equalsIgnoreCase(a.getSituacao())
                    && !"Cancelada".equalsIgnoreCase(a.getSituacao()));
}
        };
    }

    private DevolucaoDAO criarDevolucaoDAO() {
        return new DevolucaoDAO() {
            @Override public Devolucao salvar(Devolucao d) {
                d.setIdDevolucao(seqDevolucao++);
                devolucoes.add(d);
                return d;
            }
            @Override public void atualizar(Devolucao d) {
                for (int i = 0; i < devolucoes.size(); i++) {
                    if (devolucoes.get(i).getIdDevolucao() == d.getIdDevolucao()) {
                        devolucoes.set(i, d);
                        return;
                    }
                }
            }
            @Override public void remover(int id) { devolucoes.removeIf(d -> d.getIdDevolucao() == id); }
            @Override public Devolucao buscarPorId(int id) {
                return devolucoes.stream().filter(d -> d.getIdDevolucao() == id).findFirst().orElse(null);
            }
            @Override public List<Devolucao> listarTodos() { return new ArrayList<>(devolucoes); }
            @Override public List<Devolucao> listarPorAdocao(int idAdocao) {
                return devolucoes.stream().filter(d -> d.getIdAdocao() == idAdocao).collect(Collectors.toList());
            }
        };
    }

    private RegistroMedicoDAO criarRegistroMedicoDAO() {
        return new RegistroMedicoDAO() {
            @Override public RegistroMedico salvar(RegistroMedico r) {
                r.setIdRegistro(seqRegistroMedico++);
                registrosMedicos.add(r);
                return r;
            }
            @Override public void atualizar(RegistroMedico r) {
                for (int i = 0; i < registrosMedicos.size(); i++) {
                    if (registrosMedicos.get(i).getIdRegistro() == r.getIdRegistro()) {
                        registrosMedicos.set(i, r);
                        return;
                    }
                }
            }
            @Override public void remover(int id) { registrosMedicos.removeIf(r -> r.getIdRegistro() == id); }
            @Override public RegistroMedico buscarPorId(int id) {
                return registrosMedicos.stream().filter(r -> r.getIdRegistro() == id).findFirst().orElse(null);
            }
            @Override public List<RegistroMedico> listarTodos() { return new ArrayList<>(registrosMedicos); }
            @Override public List<RegistroMedico> listarPorCao(int idCao) {
                return registrosMedicos.stream().filter(r -> r.getIdCao() == idCao).collect(Collectors.toList());
            }
        };
    }

    private AnexoMedicoDAO criarAnexoMedicoDAO() {
        return new AnexoMedicoDAO() {
            @Override public AnexoMedico salvar(AnexoMedico a) {
                a.setIdAnexo(seqAnexo++);
                anexosMedicos.add(a);
                return a;
            }
            @Override public void atualizar(AnexoMedico a) {
                for (int i = 0; i < anexosMedicos.size(); i++) {
                    if (anexosMedicos.get(i).getIdAnexo() == a.getIdAnexo()) {
                        anexosMedicos.set(i, a);
                        return;
                    }
                }
            }
            @Override public void remover(int id) { anexosMedicos.removeIf(a -> a.getIdAnexo() == id); }
            @Override public AnexoMedico buscarPorId(int id) {
                return anexosMedicos.stream().filter(a -> a.getIdAnexo() == id).findFirst().orElse(null);
            }
            @Override public List<AnexoMedico> listarTodos() { return new ArrayList<>(anexosMedicos); }
            @Override public List<AnexoMedico> listarPorRegistro(int idRegistro) {
                return anexosMedicos.stream().filter(a -> a.getIdRegistro() == idRegistro).collect(Collectors.toList());
            }
        };
    }

    private ItemEssencialDAO criarItemEssencialDAO() {
        return new ItemEssencialDAO() {
            @Override public ItemEssencial salvar(ItemEssencial item) {
                item.setIdItem(seqItem++);
                itensEssenciais.add(item);
                return item;
            }
            @Override public void atualizar(ItemEssencial item) {
                for (int i = 0; i < itensEssenciais.size(); i++) {
                    if (itensEssenciais.get(i).getIdItem() == item.getIdItem()) {
                        itensEssenciais.set(i, item);
                        return;
                    }
                }
            }
            @Override public void remover(int id) { itensEssenciais.removeIf(i -> i.getIdItem() == id); }
            @Override public ItemEssencial buscarPorId(int id) {
                return itensEssenciais.stream().filter(i -> i.getIdItem() == id).findFirst().orElse(null);
            }
            @Override public List<ItemEssencial> listarTodos() { return new ArrayList<>(itensEssenciais); }
        };
    }

    private RegistroAlteracoesDAO criarRegistroAlteracoesDAO() {
        return new RegistroAlteracoesDAO() {
            @Override public RegistroAlteracoes salvar(RegistroAlteracoes r) {
                r.setIdAlteracao(seqAlteracao++);
                alteracoes.add(r);
                return r;
            }
            @Override public void atualizar(RegistroAlteracoes r) {
                for (int i = 0; i < alteracoes.size(); i++) {
                    if (alteracoes.get(i).getIdAlteracao() == r.getIdAlteracao()) {
                        alteracoes.set(i, r);
                        return;
                    }
                }
            }
            @Override public void remover(int id) { alteracoes.removeIf(r -> r.getIdAlteracao() == id); }
            @Override public RegistroAlteracoes buscarPorId(int id) {
                return alteracoes.stream().filter(r -> r.getIdAlteracao() == id).findFirst().orElse(null);
            }
            @Override public List<RegistroAlteracoes> listarTodos() { return new ArrayList<>(alteracoes); }
            @Override public List<RegistroAlteracoes> listarPorTabelaERegistro(String tabelaAlterada, int idRegistro) {
                return alteracoes.stream()
                        .filter(r -> r.getTabelaAlterada().equalsIgnoreCase(tabelaAlterada) && r.getIdRegistro() == idRegistro)
                        .collect(Collectors.toList());
            }
        };
    }

    // ==================== GETTERS DOS DAOS ====================

    public EnderecoDAO getEnderecoDAO() { return enderecoDAO; }
    public PessoaDAO getPessoaDAO() { return pessoaDAO; }
    public FuncionarioDAO getFuncionarioDAO() { return funcionarioDAO; }
    public ContaAcessoDAO getContaAcessoDAO() { return contaAcessoDAO; }
    public TutorDAO getTutorDAO() { return tutorDAO; }
    public AvaliacaoTutorDAO getAvaliacaoTutorDAO() { return avaliacaoTutorDAO; }
    public CaoDAO getCaoDAO() { return caoDAO; }
    public AdocaoDAO getAdocaoDAO() { return adocaoDAO; }
    public DevolucaoDAO getDevolucaoDAO() { return devolucaoDAO; }
    public RegistroMedicoDAO getRegistroMedicoDAO() { return registroMedicoDAO; }
    public AnexoMedicoDAO getAnexoMedicoDAO() { return anexoMedicoDAO; }
    public ItemEssencialDAO getItemEssencialDAO() { return itemEssencialDAO; }
    public RegistroAlteracoesDAO getRegistroAlteracoesDAO() { return registroAlteracoesDAO; }
}