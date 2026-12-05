package adocao.dao.jdbc;

import adocao.dao.AnexoMedicoDAO;
import adocao.model.AnexoMedico;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnexoMedicoJdbcDAO implements AnexoMedicoDAO {

    @Override
    public AnexoMedico salvar(AnexoMedico a) {
        String sql = "INSERT INTO anexoMedico (idRegistro, nomeArquivo, caminhoArquivo, tipoArquivo, tamanhoArquivo) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, a.getIdRegistro());
            ps.setString(2, a.getNomeArquivo());
            ps.setString(3, a.getCaminhoArquivo());
            ps.setString(4, a.getTipoArquivo());
            ps.setInt(5, a.getTamanhoArquivo());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) a.setIdAnexo(rs.getInt(1));
            }
            return a;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao salvar anexo médico: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void atualizar(AnexoMedico a) {
        String sql = "UPDATE anexoMedico SET idRegistro=?, nomeArquivo=?, caminhoArquivo=?, tipoArquivo=?, tamanhoArquivo=? WHERE idAnexo=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, a.getIdRegistro());
            ps.setString(2, a.getNomeArquivo());
            ps.setString(3, a.getCaminhoArquivo());
            ps.setString(4, a.getTipoArquivo());
            ps.setInt(5, a.getTamanhoArquivo());
            ps.setInt(6, a.getIdAnexo());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao atualizar anexo médico: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void remover(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM anexoMedico WHERE idAnexo=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao remover anexo médico: " + ex.getMessage(), ex);
        }
    }

    @Override
    public AnexoMedico buscarPorId(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM anexoMedico WHERE idAnexo=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar anexo médico: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<AnexoMedico> listarPorRegistro(int idRegistro) {
        List<AnexoMedico> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM anexoMedico WHERE idRegistro=?")) {
            ps.setInt(1, idRegistro);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar anexos do registro: " + ex.getMessage(), ex);
        }
        return lista;
    }

    @Override
    public List<AnexoMedico> listarTodos() {
        List<AnexoMedico> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM anexoMedico");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar anexos médicos: " + ex.getMessage(), ex);
        }
        return lista;
    }

    private AnexoMedico mapear(ResultSet rs) throws SQLException {
        return new AnexoMedico(
            rs.getInt("idAnexo"),
            rs.getInt("idRegistro"),
            rs.getString("nomeArquivo"),
            rs.getString("caminhoArquivo"),
            rs.getString("tipoArquivo"),
            rs.getInt("tamanhoArquivo")
        );
    }
}