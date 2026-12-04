package adocao.dao;

import adocao.model.Tutor;
import java.util.List;

public interface TutorDAO extends CrudDAO<Tutor> {
    Tutor buscarPorIdPessoa(int idPessoa);
    List<Tutor> listarPorStatusAptidao(String statusAptidao);
}