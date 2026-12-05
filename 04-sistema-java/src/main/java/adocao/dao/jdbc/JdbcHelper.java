package adocao.dao.jdbc;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class JdbcHelper {

    public static void setLocalDate(PreparedStatement ps, int index, LocalDate date) throws SQLException {
        if (date != null) ps.setDate(index, Date.valueOf(date));
        else ps.setNull(index, Types.DATE);
    }

    public static LocalDate getLocalDate(ResultSet rs, String col) throws SQLException {
        Date d = rs.getDate(col);
        return (d != null) ? d.toLocalDate() : null;
    }

    public static void setLocalDateTime(PreparedStatement ps, int index, LocalDateTime dt) throws SQLException {
        if (dt != null) ps.setTimestamp(index, Timestamp.valueOf(dt));
        else ps.setNull(index, Types.TIMESTAMP);
    }

    public static LocalDateTime getLocalDateTime(ResultSet rs, String col) throws SQLException {
        Timestamp ts = rs.getTimestamp(col);
        return (ts != null) ? ts.toLocalDateTime() : null;
    }

    public static void setInteger(PreparedStatement ps, int index, Integer val) throws SQLException {
        if (val != null) ps.setInt(index, val);
        else ps.setNull(index, Types.INTEGER);
    }

    public static Integer getInteger(ResultSet rs, String col) throws SQLException {
        int val = rs.getInt(col);
        return rs.wasNull() ? null : val;
    }

    public static void setDouble(PreparedStatement ps, int index, Double val) throws SQLException {
        if (val != null) ps.setDouble(index, val);
        else ps.setNull(index, Types.DECIMAL);
    }

    public static Double getDouble(ResultSet rs, String col) throws SQLException {
        double val = rs.getDouble(col);
        return rs.wasNull() ? null : val;
    }
}