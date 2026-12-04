package adocao.dao;

import adocao.model.RegistroAlteracoes;
import java.util.List;

public interface RegistroAlteracoesDAO extends CrudDAO<RegistroAlteracoes> {
    List<RegistroAlteracoes> listarPorTabelaERegistro(String tabelaAlterada, int idRegistro);
}