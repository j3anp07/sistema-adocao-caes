package adocao.dao.jdbc;

import adocao.dao.FuncionarioDAO;
import adocao.model.Funcionario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioJdbcDAO implements FuncionarioDAO {

    @Override
    public Funcionario salvar(Funcionario f) {
        String sql = "INSERT INTO funcionario (idPessoa, cargo, crmv, dataAdmissao, ativo, dataInativacao, motivoInativacao) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, f.getIdPessoa());
            ps.setString(2, f.getCargo());
            ps.setString(3, f.getCrmv());
            JdbcHelper.setLocalDate(ps, 4, f.getDataAdmissao());
            ps.setString(5, f.getAtivo());
            JdbcHelper.setLocalDate(ps, 6, f.getDataInativacao());
            ps.setString(7, f.getMotivoInativacao());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) f.setIdFuncionario(rs.getInt(1));
            }
            return f;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao salvar funcionário: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void atualizar(Funcionario f) {
        String sql = "UPDATE funcionario SET idPessoa=?, cargo=?, crmv=?, dataAdmissao=?, ativo=?, dataInativacao=?, motivoInativacao=? WHERE idFuncionario=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, f.getIdPessoa());
            ps.setString(2, f.getCargo());
            ps.setString(3, f.getCrmv());
            JdbcHelper.setLocalDate(ps, 4, f.getDataAdmissao());
            ps.setString(5, f.getAtivo());
            JdbcHelper.setLocalDate(ps, 6, f.getDataInativacao());
            ps.setString(7, f.getMotivoInativacao());
            ps.setInt(8, f.getIdFuncionario());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao atualizar funcionário: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void remover(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM funcionario WHERE idFuncionario=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao remover funcionário: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Funcionario buscarPorId(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM funcionario WHERE idFuncionario=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar funcionário: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Funcionario buscarPorIdPessoa(int idPessoa) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM funcionario WHERE idPessoa=?")) {
            ps.setInt(1, idPessoa);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar funcionário por pessoa: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Funcionario> listarAtivos() {
        List<Funcionario> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM funcionario WHERE ativo = 'S'");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar funcionários ativos: " + ex.getMessage(), ex);
        }
        return lista;
    }

    @Override
    public List<Funcionario> listarTodos() {
        List<Funcionario> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM funcionario");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar funcionários: " + ex.getMessage(), ex);
        }
        return lista;
    }

    private Funcionario mapear(ResultSet rs) throws SQLException {
        return new Funcionario(
            rs.getInt("idFuncionario"),
            rs.getInt("idPessoa"),
            rs.getString("cargo"),
            rs.getString("crmv"),
            JdbcHelper.getLocalDate(rs, "dataAdmissao"),
            rs.getString("ativo"),
            JdbcHelper.getLocalDate(rs, "dataInativacao"),
            rs.getString("motivoInativacao")
        );
    }
}