package adocao.dao;

import adocao.model.ContaAcesso;

public interface ContaAcessoDAO extends CrudDAO<ContaAcesso> {
    ContaAcesso buscarPorLogin(String login);
    ContaAcesso buscarPorIdFuncionario(int idFuncionario);
}