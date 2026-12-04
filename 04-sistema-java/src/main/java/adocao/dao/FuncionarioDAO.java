package adocao.dao;

import adocao.model.Funcionario;
import java.util.List;

public interface FuncionarioDAO extends CrudDAO<Funcionario> {
    Funcionario buscarPorIdPessoa(int idPessoa);
    List<Funcionario> listarAtivos();
}