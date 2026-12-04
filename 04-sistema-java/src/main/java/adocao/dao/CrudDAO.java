package adocao.dao;

import java.util.List;

public interface CrudDAO<T> {
    T salvar(T entidade);
    void atualizar(T entidade);
    void remover(int id);
    T buscarPorId(int id);
    List<T> listarTodos();
}