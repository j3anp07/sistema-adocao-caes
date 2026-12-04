package adocao.dao;

import adocao.model.AnexoMedico;
import java.util.List;

public interface AnexoMedicoDAO extends CrudDAO<AnexoMedico> {
    List<AnexoMedico> listarPorRegistro(int idRegistro);
}