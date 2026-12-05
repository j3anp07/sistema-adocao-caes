package adocao.dao.jdbc;

import adocao.dao.PessoaDAO;
import adocao.model.Pessoa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PessoaJdbcDAO implements PessoaDAO {

    @Override
    public Pessoa salvar(Pessoa p) {
        String sql = "INSERT INTO pessoa (nome, cpf, dataNascimento, telefone, email, idEndereco) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNome());
            ps.setString(2, p.getCpf());
            JdbcHelper.setLocalDate(ps, 3, p.getDataNascimento());
            ps.setString(4, p.getTelefone());
            ps.setString(5, p.getEmail());
            ps.setInt(6, p.getIdEndereco());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) p.setIdPessoa(rs.getInt(1));
            }
            return p;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao salvar pessoa: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void atualizar(Pessoa p) {
        String sql = "UPDATE pessoa SET nome=?, cpf=?, dataNascimento=?, telefone=?, email=?, idEndereco=? WHERE idPessoa=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getNome());
            ps.setString(2, p.getCpf());
            JdbcHelper.setLocalDate(ps, 3, p.getDataNascimento());
            ps.setString(4, p.getTelefone());
            ps.setString(5, p.getEmail());
            ps.setInt(6, p.getIdEndereco());
            ps.setInt(7, p.getIdPessoa());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao atualizar pessoa: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void remover(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM pessoa WHERE idPessoa=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao remover pessoa: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Pessoa buscarPorId(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM pessoa WHERE idPessoa=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar pessoa: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Pessoa buscarPorCpf(String cpf) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM pessoa WHERE cpf=?")) {
            ps.setString(1, cpf);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar pessoa por CPF: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Pessoa> listarTodos() {
        List<Pessoa> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM pessoa");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar pessoas: " + ex.getMessage(), ex);
        }
        return lista;
    }

    private Pessoa mapear(ResultSet rs) throws SQLException {
        return new Pessoa(
            rs.getInt("idPessoa"),
            rs.getString("nome"),
            rs.getString("cpf"),
            JdbcHelper.getLocalDate(rs, "dataNascimento"),
            rs.getString("telefone"),
            rs.getString("email"),
            rs.getInt("idEndereco")
        );
    }
}