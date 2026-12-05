package adocao.dao.jdbc;

import adocao.dao.AvaliacaoTutorDAO;
import adocao.model.AvaliacaoTutor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AvaliacaoTutorJdbcDAO implements AvaliacaoTutorDAO {

    @Override
    public AvaliacaoTutor salvar(AvaliacaoTutor a) {
        String sql = "INSERT INTO avaliacaoTutor (idTutor, idFuncionario, resultado, dataAvaliacao, justificativa) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, a.getIdTutor());
            ps.setInt(2, a.getIdFuncionario());
            ps.setString(3, a.getResultado());
            JdbcHelper.setLocalDate(ps, 4, a.getDataAvaliacao());
            ps.setString(5, a.getJustificativa());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) a.setIdAvaliacao(rs.getInt(1));
            }
            return a;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao salvar avaliação de tutor: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void atualizar(AvaliacaoTutor a) {
        String sql = "UPDATE avaliacaoTutor SET idTutor=?, idFuncionario=?, resultado=?, dataAvaliacao=?, justificativa=? WHERE idAvaliacao=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, a.getIdTutor());
            ps.setInt(2, a.getIdFuncionario());
            ps.setString(3, a.getResultado());
            JdbcHelper.setLocalDate(ps, 4, a.getDataAvaliacao());
            ps.setString(5, a.getJustificativa());
            ps.setInt(6, a.getIdAvaliacao());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao atualizar avaliação de tutor: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void remover(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM avaliacaoTutor WHERE idAvaliacao=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao remover avaliação de tutor: " + ex.getMessage(), ex);
        }
    }

    @Override
    public AvaliacaoTutor buscarPorId(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM avaliacaoTutor WHERE idAvaliacao=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar avaliação de tutor: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<AvaliacaoTutor> listarPorTutor(int idTutor) {
        List<AvaliacaoTutor> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM avaliacaoTutor WHERE idTutor=?")) {
            ps.setInt(1, idTutor);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar avaliações do tutor: " + ex.getMessage(), ex);
        }
        return lista;
    }

    @Override
    public List<AvaliacaoTutor> listarTodos() {
        List<AvaliacaoTutor> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM avaliacaoTutor");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar avaliações: " + ex.getMessage(), ex);
        }
        return lista;
    }

    private AvaliacaoTutor mapear(ResultSet rs) throws SQLException {
        return new AvaliacaoTutor(
            rs.getInt("idAvaliacao"),
            rs.getInt("idTutor"),
            rs.getInt("idFuncionario"),
            rs.getString("resultado"),
            JdbcHelper.getLocalDate(rs, "dataAvaliacao"),
            rs.getString("justificativa")
        );
    }
}