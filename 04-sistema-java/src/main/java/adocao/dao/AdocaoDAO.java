package adocao.dao;

import adocao.model.Adocao;
import java.util.List;

public interface AdocaoDAO extends CrudDAO<Adocao> {
    List<Adocao> listarPorTutor(int idTutor);
    List<Adocao> listarPorCao(int idCao);
    boolean existeAdocaoAtivaParaCao(int idCao);
}