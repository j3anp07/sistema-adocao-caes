package adocao.dao;

import adocao.model.RegistroMedico;
import java.util.List;

public interface RegistroMedicoDAO extends CrudDAO<RegistroMedico> {
    List<RegistroMedico> listarPorCao(int idCao);
}