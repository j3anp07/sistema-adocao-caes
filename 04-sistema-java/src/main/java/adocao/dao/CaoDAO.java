package adocao.dao;

import adocao.model.Cao;
import java.util.List;

public interface CaoDAO extends CrudDAO<Cao> {
    List<Cao> listarPorStatusAdocao(String statusAdocao);
    List<Cao> buscarPorNomeOuRaca(String termo);
}