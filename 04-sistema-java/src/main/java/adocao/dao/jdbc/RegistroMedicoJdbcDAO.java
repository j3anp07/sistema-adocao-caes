package adocao.dao.jdbc;

import adocao.dao.RegistroMedicoDAO;
import adocao.model.RegistroMedico;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistroMedicoJdbcDAO implements RegistroMedicoDAO {

    @Override
    public RegistroMedico salvar(RegistroMedico r) {
        String sql = "INSERT INTO registroMedico (idCao, idFuncionario, tipoAtendimento, dataAtendimento, descricao, tipoAlerta, idItemEssencial, lote, dataProximaDose, idRegistroAnterior) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, r.getIdCao());
            ps.setInt(2, r.getIdFuncionario());
            ps.setString(3, r.getTipoAtendimento());
            JdbcHelper.setLocalDate(ps, 4, r.getDataAtendimento());
            ps.setString(5, r.getDescricao());
            ps.setString(6, r.getTipoAlerta());
            JdbcHelper.setInteger(ps, 7, r.getIdItemEssencial());
            ps.setString(8, r.getLote());
            JdbcHelper.setLocalDate(ps, 9, r.getDataProximaDose());
            JdbcHelper.setInteger(ps, 10, r.getIdRegistroAnterior());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) r.setIdRegistro(rs.getInt(1));
            }
            return r;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao salvar registro médico: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void atualizar(RegistroMedico r) {
        String sql = "UPDATE registroMedico SET idCao=?, idFuncionario=?, tipoAtendimento=?, dataAtendimento=?, descricao=?, tipoAlerta=?, idItemEssencial=?, lote=?, dataProximaDose=?, idRegistroAnterior=? WHERE idRegistro=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, r.getIdCao());
            ps.setInt(2, r.getIdFuncionario());
            ps.setString(3, r.getTipoAtendimento());
            JdbcHelper.setLocalDate(ps, 4, r.getDataAtendimento());
            ps.setString(5, r.getDescricao());
            ps.setString(6, r.getTipoAlerta());
            JdbcHelper.setInteger(ps, 7, r.getIdItemEssencial());
            ps.setString(8, r.getLote());
            JdbcHelper.setLocalDate(ps, 9, r.getDataProximaDose());
            JdbcHelper.setInteger(ps, 10, r.getIdRegistroAnterior());
            ps.setInt(11, r.getIdRegistro());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao atualizar registro médico: " + ex.getMessage(), ex);
        }
    }

    @Override
    public void remover(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM registroMedico WHERE idRegistro=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao remover registro médico: " + ex.getMessage(), ex);
        }
    }

    @Override
    public RegistroMedico buscarPorId(int id) {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM registroMedico WHERE idRegistro=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
            return null;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar registro médico: " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<RegistroMedico> listarPorCao(int idCao) {
        List<RegistroMedico> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM registroMedico WHERE idCao=?")) {
            ps.setInt(1, idCao);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar registros médicos do cão: " + ex.getMessage(), ex);
        }
        return lista;
    }

    @Override
    public List<RegistroMedico> listarTodos() {
        List<RegistroMedico> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM registroMedico");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao listar registros médicos: " + ex.getMessage(), ex);
        }
        return lista;
    }

    private RegistroMedico mapear(ResultSet rs) throws SQLException {
        return new RegistroMedico(
            rs.getInt("idRegistro"),
            rs.getInt("idCao"),
            rs.getInt("idFuncionario"),
            rs.getString("tipoAtendimento"),
            JdbcHelper.getLocalDate(rs, "dataAtendimento"),
            rs.getString("descricao"),
            rs.getString("tipoAlerta"),
            JdbcHelper.getInteger(rs, "idItemEssencial"),
            rs.getString("lote"),
            JdbcHelper.getLocalDate(rs, "dataProximaDose"),
            JdbcHelper.getInteger(rs, "idRegistroAnterior")
        );
    }
}