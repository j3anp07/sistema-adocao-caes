package adocao.service;

import adocao.dao.CaoDAO;
import adocao.exception.NegocioException;
import adocao.model.Cao;

import java.time.LocalDate;
import java.util.List;

public class CaoService {

    private final CaoDAO caoDAO;

    public CaoService(CaoDAO caoDAO) {
        this.caoDAO = caoDAO;
    }

    public Cao cadastrar(Cao cao) {
        validarDadosObrigatorios(cao);

        if (cao.getDataEntrada() == null) {
            cao.setDataEntrada(LocalDate.now());
        }
        if (cao.getStatusAdocao() == null || cao.getStatusAdocao().trim().isEmpty()) {
            cao.setStatusAdocao("Disponível");
        }
        if (cao.getAtivo() == null || cao.getAtivo().trim().isEmpty()) {
            cao.setAtivo("S");
        }

        return caoDAO.salvar(cao);
    }

    public void atualizar(Cao cao) {
        if (cao == null || cao.getIdCao() <= 0) {
            throw new NegocioException("ID do cão é obrigatório para atualização.");
        }
        validarDadosObrigatorios(cao);
        caoDAO.atualizar(cao);
    }

    public void inativar(int idCao, String motivo) {
        if (motivo == null || motivo.trim().isEmpty()) {
            throw new NegocioException("O motivo da inativação do cão deve ser informado.");
        }

        Cao cao = buscarPorId(idCao);
        cao.setAtivo("N");
        cao.setDataInativacao(LocalDate.now());
        cao.setMotivoInativacao(motivo.trim());
        caoDAO.atualizar(cao);
    }

    public Cao buscarPorId(int idCao) {
        if (idCao <= 0) {
            throw new NegocioException("ID do cão inválido.");
        }
        Cao cao = caoDAO.buscarPorId(idCao);
        if (cao == null) {
            throw new NegocioException("Cão não encontrado com o ID: " + idCao);
        }
        return cao;
    }

    public List<Cao> listarDisponiveis() {
        return caoDAO.listarPorStatusAdocao("Disponível");
    }

    public List<Cao> listarTodos() {
        return caoDAO.listarTodos();
    }

    public List<Cao> pesquisar(String termo) {
        if (termo == null || termo.trim().isEmpty()) {
            return listarTodos();
        }
        return caoDAO.buscarPorNomeOuRaca(termo.trim());
    }

    private void validarDadosObrigatorios(Cao cao) {
        if (cao == null) {
            throw new NegocioException("Os dados do cão devem ser informados.");
        }
        if (cao.getNome() == null || cao.getNome().trim().isEmpty()) {
            throw new NegocioException("O nome do cão é obrigatório.");
        }
        if (cao.getRaca() == null || cao.getRaca().trim().isEmpty()) {
            throw new NegocioException("A raça do cão é obrigatória (informe a raça ou 'SRD').");
        }
        if (cao.getSexo() == null || (!cao.getSexo().equals("M") && !cao.getSexo().equals("F"))) {
            throw new NegocioException("O sexo do cão deve ser 'M' ou 'F'.");
        }
        if (cao.getIdade() < 0) {
            throw new NegocioException("A idade do cão não pode ser negativa.");
        }
        if (cao.getPorte() == null || (!cao.getPorte().equals("P") && !cao.getPorte().equals("M") && !cao.getPorte().equals("G"))) {
            throw new NegocioException("O porte do cão deve ser 'P', 'M' ou 'G'.");
        }
        if (cao.getPeso() != null && cao.getPeso() <= 0) {
            throw new NegocioException("O peso do cão deve ser maior que zero.");
        }
    }
}