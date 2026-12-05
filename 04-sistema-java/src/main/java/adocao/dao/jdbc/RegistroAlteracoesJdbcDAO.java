package adocao.dao.jdbc;

import adocao.dao.RegistroAlteracoesDAO;
import adocao.model.RegistroAlteracoes;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistroAlteracoesJdbcDAO implements RegistroAlteracoesDAO {

    @Override
    public RegistroAlteracoes salvar(RegistroAlteracoes r) {
        String sql = "INSERT INTO registroAlteracoes (idFuncionario, dataAlteracao, tabelaAlterada, idRegistro, campoAlterado, valorAnterior, valorNovo, motivo) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            JdbcHelper.setInteger(ps, 1, r.getIdFuncionario());
            JdbcHelper.setLocalDateTime(ps, 2, r.getDataAlteracao());
            ps.setString(3, r.getTabelaAlterada());
            ps.setInt(4, r.getIdRegistro());
            ps.setString(5, r.getCampoAlterado());
            ps.setString(6, r.getValorAnterior());
            ps.setString(7, r.getValorNovo());
            ps.setString(8, r.getMotivo());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) r.setIdAlteracao(rs.getInt(1));
            }
            return r;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao salvar registro de alteração: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void atualizar(RegistroAlteracoes r) {
        String sql = "UPDATE registroAlteracoes SET idFuncionario=?, dataAlteracao=?, tabelaAlterada=?, idRegistro=?, campoAlterado=?, valorAnterior=?, valorNovo=?, motivo=? WHERE idAlteracao=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            JdbcHelper.setInteger(ps, 1, r.getIdFuncionario());
            JdbcHelper.setLocalDateTime(ps, 2, r.getDataAlteracao());
            ps.setString(3, r.getTabelaAlterada());
            ps.setInt(4, r.getIdRegistro());
            ps.setString(5, r.getCampoAlterado());
            ps.setString(6, r.getValorAnterior());
            ps.setString(7, r.getValorNovo());
            ps.setString(8, r.getMotivo());
            ps.setInt(9, r.getIdAlteracao());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao atualizar registro de alteração: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void remover(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM registroAlteracoes WHERE idAlteracao=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao remover registro de alteração: " + ex.getMessage(), ex);
        }
    }

    @Override
    public RegistroAlteracoes buscarPorId(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM registroAlteracoes WHERE idAlteracao=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar registro de alteração: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<RegistroAlteracoes> listarPorTabelaERegistro(String tabelaAlterada, int idRegistro) {
        List<RegistroAlteracoes> lista = new ArrayList<>();
        String sql = "SELECT * FROM registroAlteracoes WHERE tabelaAlterada=? AND idRegistro=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tabelaAlterada);
            ps.setInt(2, idRegistro);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar histórico de alterações: " + ex.getMessage(), ex);
        }
        return lista;
    }

    @Override
    public List<RegistroAlteracoes> listarTodos() {
        List<RegistroAlteracoes> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM registroAlteracoes");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar registros de alterações: " + ex.getMessage(), ex);
        }
        return lista;
    }

    private RegistroAlteracoes mapear(ResultSet rs) throws SQLException {
        return new RegistroAlteracoes(
            rs.getInt("idAlteracao"),
            JdbcHelper.getInteger(rs, "idFuncionario"),
            JdbcHelper.getLocalDateTime(rs, "dataAlteracao"),
            rs.getString("tabelaAlterada"),
            rs.getInt("idRegistro"),
            rs.getString("campoAlterado"),
            rs.getString("valorAnterior"),
            rs.getString("valorNovo"),
            rs.getString("motivo")
        );
    }
}