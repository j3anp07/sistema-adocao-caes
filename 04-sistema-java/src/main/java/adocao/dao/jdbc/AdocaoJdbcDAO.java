package adocao.dao.jdbc;

import adocao.dao.AdocaoDAO;
import adocao.model.Adocao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdocaoJdbcDAO implements AdocaoDAO {

    @Override
    public Adocao salvar(Adocao a) {
        String sql = "INSERT INTO adocao (idCao, idTutor, idFuncionario, dataAdocao, termoAssinado, dataAssinatura, situacao, observacoes, idGerenteAutorizacao) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, a.getIdCao());
            ps.setInt(2, a.getIdTutor());
            ps.setInt(3, a.getIdFuncionario());
            JdbcHelper.setLocalDate(ps, 4, a.getDataAdocao());
            ps.setString(5, a.getTermoAssinado());
            JdbcHelper.setLocalDate(ps, 6, a.getDataAssinatura());
            ps.setString(7, a.getSituacao());
            ps.setString(8, a.getObservacoes());
            JdbcHelper.setInteger(ps, 9, a.getIdGerenteAutorizacao());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) a.setIdAdocao(rs.getInt(1));
            }
            return a;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao salvar adoção: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void atualizar(Adocao a) {
        String sql = "UPDATE adocao SET idCao=?, idTutor=?, idFuncionario=?, dataAdocao=?, termoAssinado=?, dataAssinatura=?, situacao=?, observacoes=?, idGerenteAutorizacao=? WHERE idAdocao=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, a.getIdCao());
            ps.setInt(2, a.getIdTutor());
            ps.setInt(3, a.getIdFuncionario());
            JdbcHelper.setLocalDate(ps, 4, a.getDataAdocao());
            ps.setString(5, a.getTermoAssinado());
            JdbcHelper.setLocalDate(ps, 6, a.getDataAssinatura());
            ps.setString(7, a.getSituacao());
            ps.setString(8, a.getObservacoes());
            JdbcHelper.setInteger(ps, 9, a.getIdGerenteAutorizacao());
            ps.setInt(10, a.getIdAdocao());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao atualizar adoção: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void remover(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM adocao WHERE idAdocao=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao remover adoção: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Adocao buscarPorId(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM adocao WHERE idAdocao=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar adoção: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Adocao> listarPorTutor(int idTutor) {
        List<Adocao> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM adocao WHERE idTutor=?")) {
            ps.setInt(1, idTutor);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar adoções por tutor: " + ex.getMessage(), ex);
        }
        return lista;
    }

    @Override
    public List<Adocao> listarPorCao(int idCao) {
        List<Adocao> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM adocao WHERE idCao=?")) {
            ps.setInt(1, idCao);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar adoções por cão: " + ex.getMessage(), ex);
        }
        return lista;
    }

    @Override
    public boolean existeAdocaoAtivaParaCao(int idCao) {
        String sql = "SELECT COUNT(*) FROM adocao WHERE idCao=? AND situacao IN ('EM_ANDAMENTO', 'CONCLUIDA')";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCao);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
            return false;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao verificar adoção ativa: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Adocao> listarTodos() {
        List<Adocao> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM adocao");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar adoções: " + ex.getMessage(), ex);
        }
        return lista;
    }

    private Adocao mapear(ResultSet rs) throws SQLException {
        return new Adocao(
            rs.getInt("idAdocao"),
            rs.getInt("idCao"),
            rs.getInt("idTutor"),
            rs.getInt("idFuncionario"),
            JdbcHelper.getLocalDate(rs, "dataAdocao"),
            rs.getString("termoAssinado"),
            JdbcHelper.getLocalDate(rs, "dataAssinatura"),
            rs.getString("situacao"),
            rs.getString("observacoes"),
            JdbcHelper.getInteger(rs, "idGerenteAutorizacao")
        );
    }
}