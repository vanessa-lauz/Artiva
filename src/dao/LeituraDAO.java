package dao;

import database.Conexao;
import model.Leitura;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LeituraDAO {

    public Leitura buscarPorId(int id) {
        String sql = "SELECT id_leitura, titulo, texto FROM leituras WHERE id_leitura = ?";
        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Leitura(rs.getInt("id_leitura"),
                            rs.getString("titulo"), rs.getString("texto"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean editar(Leitura leitura) {
        String sql = "INSERT INTO leituras (id_leitura, titulo, texto) VALUES (?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE titulo = VALUES(titulo), texto = VALUES(texto)";
        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, leitura.getIdLeitura());
            ps.setString(2, leitura.getTitulo());
            ps.setString(3, leitura.getTexto());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean excluir(int id) {
        String sql = "DELETE FROM leituras WHERE id_leitura = ?";
        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}