package adocao.service;

import adocao.dao.AvaliacaoTutorDAO;
import adocao.dao.EnderecoDAO;
import adocao.dao.PessoaDAO;
import adocao.dao.TutorDAO;
import adocao.exception.NegocioException;
import adocao.model.AvaliacaoTutor;
import adocao.model.Endereco;
import adocao.model.Pessoa;
import adocao.model.Tutor;

import java.time.LocalDate;
import java.util.List;

public class TutorService {

    private final EnderecoDAO enderecoDAO;
    private final PessoaDAO pessoaDAO;
    private final TutorDAO tutorDAO;
    private final AvaliacaoTutorDAO avaliacaoTutorDAO;

    public TutorService(EnderecoDAO enderecoDAO,
                        PessoaDAO pessoaDAO,
                        TutorDAO tutorDAO,
                        AvaliacaoTutorDAO avaliacaoTutorDAO) {
        this.enderecoDAO = enderecoDAO;
        this.pessoaDAO = pessoaDAO;
        this.tutorDAO = tutorDAO;
        this.avaliacaoTutorDAO = avaliacaoTutorDAO;
    }

    public Tutor cadastrarTutorCompleto(Endereco endereco, Pessoa pessoa, Tutor tutor) {
        validarEndereco(endereco);
        validarPessoa(pessoa);
        validarTutor(tutor);

        Pessoa pessoaExistente = pessoaDAO.buscarPorCpf(pessoa.getCpf());
        if (pessoaExistente != null) {
            Tutor tutorExistente = tutorDAO.buscarPorIdPessoa(pessoaExistente.getIdPessoa());
            if (tutorExistente != null) {
                throw new NegocioException("Já existe um tutor cadastrado com o CPF informado.");
            }
            pessoa.setIdPessoa(pessoaExistente.getIdPessoa());
        }

        Endereco enderecoSalvo;
        if (endereco.getIdEndereco() <= 0) {
            enderecoSalvo = enderecoDAO.salvar(endereco);
        } else {
            enderecoDAO.atualizar(endereco);
            enderecoSalvo = endereco;
        }

        pessoa.setIdEndereco(enderecoSalvo.getIdEndereco());

        Pessoa pessoaSalva;
        if (pessoa.getIdPessoa() <= 0) {
            pessoaSalva = pessoaDAO.salvar(pessoa);
        } else {
            pessoaDAO.atualizar(pessoa);
            pessoaSalva = pessoa;
        }

        tutor.setIdPessoa(pessoaSalva.getIdPessoa());
        if (tutor.getStatusAptidao() == null || tutor.getStatusAptidao().trim().isEmpty()) {
            tutor.setStatusAptidao("Pendente");
        }
        if (tutor.getAtivo() == null || tutor.getAtivo().trim().isEmpty()) {
            tutor.setAtivo("S");
        }

        return tutorDAO.salvar(tutor);
    }

    public void registrarAvaliacao(AvaliacaoTutor avaliacao) {
        if (avaliacao == null || avaliacao.getIdTutor() <= 0 || avaliacao.getIdFuncionario() <= 0) {
            throw new NegocioException("Tutor e funcionário avaliador são obrigatórios.");
        }
        if (avaliacao.getResultado() == null || avaliacao.getResultado().trim().isEmpty()) {
            throw new NegocioException("O resultado da avaliação é obrigatório.");
        }

        Tutor tutor = buscarPorId(avaliacao.getIdTutor());

        if (avaliacao.getDataAvaliacao() == null) {
            avaliacao.setDataAvaliacao(LocalDate.now());
        }

        avaliacaoTutorDAO.salvar(avaliacao);

        tutor.setStatusAptidao(avaliacao.getResultado());
        tutorDAO.atualizar(tutor);
    }

    public Tutor buscarPorId(int idTutor) {
        if (idTutor <= 0) {
            throw new NegocioException("ID do tutor inválido.");
        }
        Tutor tutor = tutorDAO.buscarPorId(idTutor);
        if (tutor == null) {
            throw new NegocioException("Tutor não encontrado com o ID: " + idTutor);
        }
        return tutor;
    }

    public List<Tutor> listarAptos() {
        return tutorDAO.listarPorStatusAptidao("Apto");
    }

    public List<Tutor> listarTodos() {
        return tutorDAO.listarTodos();
    }

    public List<AvaliacaoTutor> listarAvaliacoesDoTutor(int idTutor) {
        return avaliacaoTutorDAO.listarPorTutor(idTutor);
    }

    private void validarEndereco(Endereco e) {
        if (e == null) {
            throw new NegocioException("Os dados de endereço são obrigatórios.");
        }
        if (e.getLogradouro() == null || e.getLogradouro().trim().isEmpty()) {
            throw new NegocioException("O logradouro é obrigatório.");
        }
        if (e.getCidade() == null || e.getCidade().trim().isEmpty()) {
            throw new NegocioException("A cidade é obrigatória.");
        }
        if (e.getUf() == null || e.getUf().trim().length() != 2) {
            throw new NegocioException("A UF deve conter 2 caracteres.");
        }
    }

    private void validarPessoa(Pessoa p) {
        if (p == null) {
            throw new NegocioException("Os dados pessoais são obrigatórios.");
        }
        if (p.getNome() == null || p.getNome().trim().isEmpty()) {
            throw new NegocioException("O nome completo é obrigatório.");
        }
        if (p.getCpf() == null || p.getCpf().replaceAll("\\D", "").length() != 11) {
            throw new NegocioException("CPF inválido. Deve conter 11 dígitos.");
        }
    }

    private void validarTutor(Tutor t) {
        if (t == null) {
            throw new NegocioException("Os dados do perfil de tutor são obrigatórios.");
        }
        if (t.getRenda() < 0) {
            throw new NegocioException("A renda não pode ser negativa.");
        }
        if (t.getTipoMoradia() == null || t.getTipoMoradia().trim().isEmpty()) {
            throw new NegocioException("O tipo de moradia é obrigatório.");
        }
    }
}