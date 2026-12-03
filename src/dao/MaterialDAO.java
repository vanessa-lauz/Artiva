package dao;

import database.Conexao;
import util.daoUtil;
import model.Material;
import model.tipoMaterial;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MaterialDAO {

    public List<Material> listarTodas() {
        List<Material> lista = new ArrayList<>();
        String sql = "SELECT * FROM materias";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(new Material(
                        rs.getInt("id_material"),
                        rs.getString("nome"),
                        rs.getString("descricao"),
                        converterTipo(rs.getString("tipo"))
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar técnicas: " + e.getMessage());
        }
        return lista;
    }
    private tipoMaterial converterTipo(String texto) {
        if (texto == null || texto.isBlank()) return null;      // tipo é opcional no banco
        try {
            return tipoMaterial.valueOf(texto.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;                                         // texto que não existe no enum
        }
    }

    public boolean criar(String nome, String descricao, tipoMaterial tipo) {
        String sql = "INSERT INTO materiais (nome, descricao, tipo) VALUES (?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nome);
            ps.setString(2, daoUtil.vazioParaNull(descricao));
            ps.setString(3, tipo == null ? null : tipo.name());   // enum -> texto
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao criar material: " + e.getMessage());
            return false;
        }
    }

    public boolean editar(int idMaterial, String nome, String descricao) {
        String sql = "UPDATE materiais SET nome = ?, descricao = ? WHERE id_material = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nome);
            ps.setString(2, daoUtil.vazioParaNull(descricao));
            ps.setInt(3, idMaterial);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao editar técnica: " + e.getMessage());
            return false;
        }
    }

    public boolean deletar(int idMaterial) {
        String sql = "DELETE FROM tecnicas WHERE id_tecnica = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idMaterial);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao deletar técnica: " + e.getMessage());
            return false;
        }
    }
}
