package dao;

import database.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AvaliacaoDAO {

    // Salva ou atualiza a avaliação
    public boolean salvar(int idUsuario, int idObra, String nivel) {
        String sql = "INSERT INTO avaliacoes_obra (id_usuario, id_obra, nivel) VALUES (?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE nivel = VALUES(nivel)";
        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            ps.setInt(2, idObra);
            ps.setString(3, nivel);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Ids das obras que o usuário classificou com esse nível
    public List<Integer> listarIdsPorNivel(int idUsuario, String nivel) {
        List<Integer> ids = new ArrayList<>();
        String sql = "SELECT id_obra FROM avaliacoes_obra WHERE id_usuario = ? AND nivel = ?";
        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            ps.setString(2, nivel);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                ids.add(rs.getInt("id_obra"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ids;
    }
}