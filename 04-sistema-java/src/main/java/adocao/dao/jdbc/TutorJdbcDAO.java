package adocao.dao.jdbc;

import adocao.dao.TutorDAO;
import adocao.model.Tutor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TutorJdbcDAO implements TutorDAO {

    @Override
    public Tutor salvar(Tutor t) {
        String sql = "INSERT INTO tutor (idPessoa, ocupacao, renda, tipoMoradia, statusAptidao, observacoesAnimais, ativo, dataInativacao, motivoInativacao) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, t.getIdPessoa());
            ps.setString(2, t.getOcupacao());
            ps.setDouble(3, t.getRenda());
            ps.setString(4, t.getTipoMoradia());
            ps.setString(5, t.getStatusAptidao());
            ps.setString(6, t.getObservacoesAnimais());
            ps.setString(7, t.getAtivo());
            JdbcHelper.setLocalDate(ps, 8, t.getDataInativacao());
            ps.setString(9, t.getMotivoInativacao());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) t.setIdTutor(rs.getInt(1));
            }
            return t;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao salvar tutor: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void atualizar(Tutor t) {
        String sql = "UPDATE tutor SET idPessoa=?, ocupacao=?, renda=?, tipoMoradia=?, statusAptidao=?, observacoesAnimais=?, ativo=?, dataInativacao=?, motivoInativacao=? WHERE idTutor=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, t.getIdPessoa());
            ps.setString(2, t.getOcupacao());
            ps.setDouble(3, t.getRenda());
            ps.setString(4, t.getTipoMoradia());
            ps.setString(5, t.getStatusAptidao());
            ps.setString(6, t.getObservacoesAnimais());
            ps.setString(7, t.getAtivo());
            JdbcHelper.setLocalDate(ps, 8, t.getDataInativacao());
            ps.setString(9, t.getMotivoInativacao());
            ps.setInt(10, t.getIdTutor());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao atualizar tutor: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void remover(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM tutor WHERE idTutor=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao remover tutor: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Tutor buscarPorId(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM tutor WHERE idTutor=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar tutor: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Tutor buscarPorIdPessoa(int idPessoa) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM tutor WHERE idPessoa=?")) {
            ps.setInt(1, idPessoa);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar tutor por pessoa: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Tutor> listarPorStatusAptidao(String statusAptidao) {
        List<Tutor> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM tutor WHERE statusAptidao=?")) {
            ps.setString(1, statusAptidao);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar tutores por aptidão: " + ex.getMessage(), ex);
        }
        return lista;
    }

    @Override
    public List<Tutor> listarTodos() {
        List<Tutor> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM tutor");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar tutores: " + ex.getMessage(), ex);
        }
        return lista;
    }

    private Tutor mapear(ResultSet rs) throws SQLException {
        return new Tutor(
            rs.getInt("idTutor"),
            rs.getInt("idPessoa"),
            rs.getString("ocupacao"),
            rs.getDouble("renda"),
            rs.getString("tipoMoradia"),
            rs.getString("statusAptidao"),
            rs.getString("observacoesAnimais"),
            rs.getString("ativo"),
            JdbcHelper.getLocalDate(rs, "dataInativacao"),
            rs.getString("motivoInativacao")
        );
    }
}