package adocao.dao;

import adocao.model.Devolucao;
import java.util.List;

public interface DevolucaoDAO extends CrudDAO<Devolucao> {
    List<Devolucao> listarPorAdocao(int idAdocao);
}