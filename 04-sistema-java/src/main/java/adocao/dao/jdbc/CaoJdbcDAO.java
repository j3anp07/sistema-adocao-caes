package adocao.dao.jdbc;

import adocao.dao.CaoDAO;
import adocao.model.Cao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CaoJdbcDAO implements CaoDAO {

    @Override
    public Cao salvar(Cao c) {
        String sql = "INSERT INTO cao (nome, raca, sexo, idade, porte, condicaoSaude, dataEntrada, origem, statusAdocao, peso, castrado, ativo, dataInativacao, motivoInativacao, pelagemCor, temperamento) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, c.getNome());
            ps.setString(2, c.getRaca());
            ps.setString(3, c.getSexo());
            ps.setInt(4, c.getIdade());
            ps.setString(5, c.getPorte());
            ps.setString(6, c.getCondicaoSaude());
            JdbcHelper.setLocalDate(ps, 7, c.getDataEntrada());
            ps.setString(8, c.getOrigem());
            ps.setString(9, c.getStatusAdocao());
            JdbcHelper.setDouble(ps, 10, c.getPeso());
            ps.setString(11, c.getCastrado());
            ps.setString(12, c.getAtivo());
            JdbcHelper.setLocalDate(ps, 13, c.getDataInativacao());
            ps.setString(14, c.getMotivoInativacao());
            ps.setString(15, c.getPelagemCor());
            ps.setString(16, c.getTemperamento());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) c.setIdCao(rs.getInt(1));
            }
            return c;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao salvar cão: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void atualizar(Cao c) {
        String sql = "UPDATE cao SET nome=?, raca=?, sexo=?, idade=?, porte=?, condicaoSaude=?, dataEntrada=?, origem=?, statusAdocao=?, peso=?, castrado=?, ativo=?, dataInativacao=?, motivoInativacao=?, pelagemCor=?, temperamento=? WHERE idCao=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getNome());
            ps.setString(2, c.getRaca());
            ps.setString(3, c.getSexo());
            ps.setInt(4, c.getIdade());
            ps.setString(5, c.getPorte());
            ps.setString(6, c.getCondicaoSaude());
            JdbcHelper.setLocalDate(ps, 7, c.getDataEntrada());
            ps.setString(8, c.getOrigem());
            ps.setString(9, c.getStatusAdocao());
            JdbcHelper.setDouble(ps, 10, c.getPeso());
            ps.setString(11, c.getCastrado());
            ps.setString(12, c.getAtivo());
            JdbcHelper.setLocalDate(ps, 13, c.getDataInativacao());
            ps.setString(14, c.getMotivoInativacao());
            ps.setString(15, c.getPelagemCor());
            ps.setString(16, c.getTemperamento());
            ps.setInt(17, c.getIdCao());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao atualizar cão: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void remover(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM cao WHERE idCao=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao remover cão: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Cao buscarPorId(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM cao WHERE idCao=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar cão: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Cao> listarPorStatusAdocao(String statusAdocao) {
        List<Cao> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM cao WHERE statusAdocao=?")) {
            ps.setString(1, statusAdocao);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar cães por status: " + ex.getMessage(), ex);
        }
        return lista;
    }

    @Override
    public List<Cao> buscarPorNomeOuRaca(String termo) {
        List<Cao> lista = new ArrayList<>();
        String sql = "SELECT * FROM cao WHERE LOWER(nome) LIKE ? OR LOWER(raca) LIKE ?";
        String filtro = "%" + (termo != null ? termo.trim().toLowerCase() : "") + "%";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, filtro);
            ps.setString(2, filtro);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar cães: " + ex.getMessage(), ex);
        }
        return lista;
    }

    @Override
    public List<Cao> listarTodos() {
        List<Cao> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM cao");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar cães: " + ex.getMessage(), ex);
        }
        return lista;
    }

    private Cao mapear(ResultSet rs) throws SQLException {
        return new Cao(
            rs.getInt("idCao"),
            rs.getString("nome"),
            rs.getString("raca"),
            rs.getString("sexo"),
            rs.getInt("idade"),
            rs.getString("porte"),
            rs.getString("condicaoSaude"),
            JdbcHelper.getLocalDate(rs, "dataEntrada"),
            rs.getString("origem"),
            rs.getString("statusAdocao"),
            JdbcHelper.getDouble(rs, "peso"),
            rs.getString("castrado"),
            rs.getString("ativo"),
            JdbcHelper.getLocalDate(rs, "dataInativacao"),
            rs.getString("motivoInativacao"),
            rs.getString("pelagemCor"),
            rs.getString("temperamento")
        );
    }
}