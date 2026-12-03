package util;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;

public class daoUtil {

    // "" ou só espaços viram null
    public static String vazioParaNull(String s) {
        return (s == null || s.trim().isEmpty()) ? null : s.trim();
    }

    public static void setIntOuNull(PreparedStatement ps, int posicao, Integer valor) throws SQLException {
        if (valor == null) ps.setNull(posicao, Types.INTEGER);
        else ps.setInt(posicao, valor);
    }
}