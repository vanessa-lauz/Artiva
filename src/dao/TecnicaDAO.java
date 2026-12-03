package dao;

import database.Conexao;
import util.daoUtil;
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
                        rs.getString("descricao"),
                        rs.getString("imagem")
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
                        rs.getString("descricao"),
                        rs.getString("imagem")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar técnicas: " + e.getMessage());
        }
        return lista;
    }

    public boolean criar(String nome, String descricao, String imagem) {
        String sql = "INSERT INTO tecnicas (nome, descricao, imagem) VALUES (?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nome);
            ps.setString(2, daoUtil.vazioParaNull(descricao));
            ps.setString(3, daoUtil.vazioParaNull(imagem));
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao criar técnica: " + e.getMessage());
            return false;
        }
    }

    public boolean editar(int idTecnica, String nome, String descricao, String imagem) {
        String sql = "UPDATE tecnicas SET nome = ?, descricao = ?, imagem = ? WHERE id_tecnica = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nome);
            ps.setString(2, daoUtil.vazioParaNull(descricao));
            ps.setString(3, daoUtil.vazioParaNull(imagem));
            ps.setInt(4, idTecnica);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao editar técnica: " + e.getMessage());
            return false;
        }
    }

    public boolean deletar(int idTecnica) {
        String sql = "DELETE FROM tecnicas WHERE id_tecnica = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idTecnica);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao deletar técnica: " + e.getMessage());
            return false;
        }
    }
}