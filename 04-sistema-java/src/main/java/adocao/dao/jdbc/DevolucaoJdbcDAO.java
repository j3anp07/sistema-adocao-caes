package adocao.dao.jdbc;

import adocao.dao.DevolucaoDAO;
import adocao.model.Devolucao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DevolucaoJdbcDAO implements DevolucaoDAO {

    @Override
    public Devolucao salvar(Devolucao d) {
        String sql = "INSERT INTO devolucao (idAdocao, dataDevolucao, motivo, condicaoSaude, idFuncionario) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, d.getIdAdocao());
            JdbcHelper.setLocalDate(ps, 2, d.getDataDevolucao());
            ps.setString(3, d.getMotivo());
            ps.setString(4, d.getCondicaoSaude());
            ps.setInt(5, d.getIdFuncionario());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) d.setIdDevolucao(rs.getInt(1));
            }
            return d;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao salvar devolução: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void atualizar(Devolucao d) {
        String sql = "UPDATE devolucao SET idAdocao=?, dataDevolucao=?, motivo=?, condicaoSaude=?, idFuncionario=? WHERE idDevolucao=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, d.getIdAdocao());
            JdbcHelper.setLocalDate(ps, 2, d.getDataDevolucao());
            ps.setString(3, d.getMotivo());
            ps.setString(4, d.getCondicaoSaude());
            ps.setInt(5, d.getIdFuncionario());
            ps.setInt(6, d.getIdDevolucao());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao atualizar devolução: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void remover(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM devolucao WHERE idDevolucao=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao remover devolução: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Devolucao buscarPorId(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM devolucao WHERE idDevolucao=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar devolução: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Devolucao> listarPorAdocao(int idAdocao) {
        List<Devolucao> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM devolucao WHERE idAdocao=?")) {
            ps.setInt(1, idAdocao);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar devoluções por adoção: " + ex.getMessage(), ex);
        }
        return lista;
    }

    @Override
    public List<Devolucao> listarTodos() {
        List<Devolucao> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM devolucao");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar devoluções: " + ex.getMessage(), ex);
        }
        return lista;
    }

    private Devolucao mapear(ResultSet rs) throws SQLException {
        return new Devolucao(
            rs.getInt("idDevolucao"),
            rs.getInt("idAdocao"),
            JdbcHelper.getLocalDate(rs, "dataDevolucao"),
            rs.getString("motivo"),
            rs.getString("condicaoSaude"),
            rs.getInt("idFuncionario")
        );
    }
}