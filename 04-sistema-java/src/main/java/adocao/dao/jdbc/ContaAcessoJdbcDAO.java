package adocao.dao.jdbc;

import adocao.dao.ContaAcessoDAO;
import adocao.model.ContaAcesso;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContaAcessoJdbcDAO implements ContaAcessoDAO {

    @Override
    public ContaAcesso salvar(ContaAcesso c) {
        String sql = "INSERT INTO contaAcesso (idFuncionario, login, senhaHash, ativo, tentativasFalhas, dataFimBloqueio) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, c.getIdFuncionario());
            ps.setString(2, c.getLogin());
            ps.setString(3, c.getSenhaHash());
            ps.setString(4, c.getAtivo());
            ps.setInt(5, c.getTentativasFalhas());
            JdbcHelper.setLocalDateTime(ps, 6, c.getDataFimBloqueio());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) c.setIdConta(rs.getInt(1));
            }
            return c;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao salvar conta de acesso: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void atualizar(ContaAcesso c) {
        String sql = "UPDATE contaAcesso SET idFuncionario=?, login=?, senhaHash=?, ativo=?, tentativasFalhas=?, dataFimBloqueio=? WHERE idConta=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, c.getIdFuncionario());
            ps.setString(2, c.getLogin());
            ps.setString(3, c.getSenhaHash());
            ps.setString(4, c.getAtivo());
            ps.setInt(5, c.getTentativasFalhas());
            JdbcHelper.setLocalDateTime(ps, 6, c.getDataFimBloqueio());
            ps.setInt(7, c.getIdConta());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao atualizar conta de acesso: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void remover(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM contaAcesso WHERE idConta=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao remover conta de acesso: " + ex.getMessage(), ex);
        }
    }

    @Override
    public ContaAcesso buscarPorId(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM contaAcesso WHERE idConta=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar conta por ID: " + ex.getMessage(), ex);
        }
    }

    @Override
    public ContaAcesso buscarPorLogin(String login) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM contaAcesso WHERE login=?")) {
            ps.setString(1, login);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar conta por login: " + ex.getMessage(), ex);
        }
    }

    @Override
    public ContaAcesso buscarPorIdFuncionario(int idFuncionario) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM contaAcesso WHERE idFuncionario=?")) {
            ps.setInt(1, idFuncionario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar conta por funcionário: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<ContaAcesso> listarTodos() {
        List<ContaAcesso> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM contaAcesso");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar contas de acesso: " + ex.getMessage(), ex);
        }
        return lista;
    }

    private ContaAcesso mapear(ResultSet rs) throws SQLException {
        return new ContaAcesso(
            rs.getInt("idConta"),
            rs.getInt("idFuncionario"),
            rs.getString("login"),
            rs.getString("senhaHash"),
            rs.getString("ativo"),
            rs.getInt("tentativasFalhas"),
            JdbcHelper.getLocalDateTime(rs, "dataFimBloqueio")
        );
    }
}