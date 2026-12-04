package adocao.dao;

import adocao.model.AvaliacaoTutor;
import java.util.List;

public interface AvaliacaoTutorDAO extends CrudDAO<AvaliacaoTutor> {
    List<AvaliacaoTutor> listarPorTutor(int idTutor);
}