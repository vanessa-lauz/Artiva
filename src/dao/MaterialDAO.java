package dao;

import database.Conexao;
import model.Estilo;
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
    private static final String COLUNAS =
            "id_material, nome, descricao, tipo, imagem";
    public List<Material> listarTodas() {
        List<Material> lista = new ArrayList<>();
        String sql = "SELECT * FROM materiais";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(new Material(
                        rs.getInt("id_material"),
                        rs.getString("nome"),
                        rs.getString("descricao"),
                        converterTipo(rs.getString("tipo")),
                        rs.getString("imagem")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar técnicas: " + e.getMessage());
        }
        return lista;
    }

    public Material buscarPorId(int idMaterial) {
        String sql = "SELECT " + COLUNAS + " FROM materiais WHERE id_material = ?";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idMaterial);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Material(
                            rs.getInt("id_material"),
                            rs.getString("nome"),
                            rs.getString("descricao"),
                            converterTipo(rs.getString("tipo")),
                            rs.getString("imagem"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar material por id: " + e.getMessage());
        }
        return null;
    }


    private tipoMaterial converterTipo(String texto) {
        if (texto == null || texto.isBlank()) return null;      // tipo é opcional no banco
        try {
            return tipoMaterial.valueOf(texto.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;                                         // texto que não existe no enum
        }
    }

    public boolean criar(String nome, String descricao, tipoMaterial tipo, String imagem) {
        String sql = "INSERT INTO materiais (nome, descricao, tipo, imagem) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nome);
            ps.setString(2, daoUtil.vazioParaNull(descricao));
            ps.setString(3, tipo == null ? null : tipo.name());
            ps.setString(4, imagem);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao criar material: " + e.getMessage());
            return false;
        }
    }

    public boolean editar(int idMaterial, String nome, String descricao, tipoMaterial tipo, String imagem) {
        String sql = "UPDATE materiais SET nome = ?, descricao = ?, tipo = ?, imagem=? WHERE id_material = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nome);
            ps.setString(2, daoUtil.vazioParaNull(descricao));
            ps.setString(3, tipo == null ? null : tipo.name());
            ps.setString(4, imagem);
            ps.setInt(5, idMaterial);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao editar material: " + e.getMessage());
            return false;
        }
    }

    public boolean deletar(int idMaterial) {
        String sql = "DELETE FROM materiais WHERE id_material = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idMaterial);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao deletar material: " + e.getMessage());
            return false;
        }
    }
}
