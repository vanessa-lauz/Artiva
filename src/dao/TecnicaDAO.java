package dao;

import database.Conexao;
import model.Tecnica;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TecnicaDAO {

    public Tecnica buscarPorId(int id) {
        String sql = "SELECT * FROM tecnicas WHERE id_tecnica = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Tecnica(
                        rs.getInt("id_tecnica"),
                        rs.getString("nome"),
                        rs.getString("descricao")
                );
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar técnica por ID: " + e.getMessage());
        }
        return null;
    }

    public List<Tecnica> listarTodas() {
        List<Tecnica> lista = new ArrayList<>();
        String sql = "SELECT * FROM tecnicas";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(new Tecnica(
                        rs.getInt("id_tecnica"),
                        rs.getString("nome"),
                        rs.getString("descricao")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar técnicas: " + e.getMessage());
        }
        return lista;
    }
}