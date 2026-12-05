package adocao.dao.jdbc;

import adocao.dao.EnderecoDAO;
import adocao.model.Endereco;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnderecoJdbcDAO implements EnderecoDAO {

    @Override
    public Endereco salvar(Endereco e) {
        String sql = "INSERT INTO endereco (logradouro, numero, bairro, cidade, uf, cep, complemento) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, e.getLogradouro());
            ps.setString(2, e.getNumero());
            ps.setString(3, e.getBairro());
            ps.setString(4, e.getCidade());
            ps.setString(5, e.getUf());
            ps.setString(6, e.getCep());
            ps.setString(7, e.getComplemento());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) e.setIdEndereco(rs.getInt(1));
            }
            return e;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao salvar endereço: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void atualizar(Endereco e) {
        String sql = "UPDATE endereco SET logradouro=?, numero=?, bairro=?, cidade=?, uf=?, cep=?, complemento=? WHERE idEndereco=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getLogradouro());
            ps.setString(2, e.getNumero());
            ps.setString(3, e.getBairro());
            ps.setString(4, e.getCidade());
            ps.setString(5, e.getUf());
            ps.setString(6, e.getCep());
            ps.setString(7, e.getComplemento());
            ps.setInt(8, e.getIdEndereco());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao atualizar endereço: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void remover(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM endereco WHERE idEndereco=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao remover endereço: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Endereco buscarPorId(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM endereco WHERE idEndereco=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar endereço: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Endereco> listarTodos() {
        List<Endereco> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM endereco");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar endereços: " + ex.getMessage(), ex);
        }
        return lista;
    }

    private Endereco mapear(ResultSet rs) throws SQLException {
        return new Endereco(
            rs.getInt("idEndereco"),
            rs.getString("logradouro"),
            rs.getString("numero"),
            rs.getString("bairro"),
            rs.getString("cidade"),
            rs.getString("uf"),
            rs.getString("cep"),
            rs.getString("complemento")
        );
    }
}