package adocao.dao;

import adocao.model.Pessoa;

public interface PessoaDAO extends CrudDAO<Pessoa> {
    Pessoa buscarPorCpf(String cpf);
}