package adocao.dao.jdbc;

import adocao.dao.ItemEssencialDAO;
import adocao.model.ItemEssencial;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemEssencialJdbcDAO implements ItemEssencialDAO {

    @Override
    public ItemEssencial salvar(ItemEssencial i) {
        String sql = "INSERT INTO itemEssencial (nome, tipo, ativo) VALUES (?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, i.getNome());
            ps.setString(2, i.getTipo());
            ps.setString(3, i.getAtivo());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) i.setIdItem(rs.getInt(1));
            }
            return i;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao salvar item essencial: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void atualizar(ItemEssencial i) {
        String sql = "UPDATE itemEssencial SET nome=?, tipo=?, ativo=? WHERE idItem=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, i.getNome());
            ps.setString(2, i.getTipo());
            ps.setString(3, i.getAtivo());
            ps.setInt(4, i.getIdItem());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao atualizar item essencial: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void remover(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM itemEssencial WHERE idItem=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao remover item essencial: " + ex.getMessage(), ex);
        }
    }

    @Override
    public ItemEssencial buscarPorId(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM itemEssencial WHERE idItem=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar item essencial: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<ItemEssencial> listarTodos() {
        List<ItemEssencial> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM itemEssencial");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar itens essenciais: " + ex.getMessage(), ex);
        }
        return lista;
    }

    private ItemEssencial mapear(ResultSet rs) throws SQLException {
        return new ItemEssencial(
            rs.getInt("idItem"),
            rs.getString("nome"),
            rs.getString("tipo"),
            rs.getString("ativo")
        );
    }
}