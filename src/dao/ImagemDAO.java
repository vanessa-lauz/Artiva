package dao;

import database.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ImagemDAO {

    public boolean adicionar(String entidade, int idEntidade, String caminho) {
        try (Connection conn = Conexao.conectar()) {
            return adicionar(conn, entidade, idEntidade, caminho);
        } catch (SQLException e) {
            System.out.println("Erro ao adicionar imagem: " + e.getMessage());
            return false;
        }
    }

    // versão que recebe a conexão (para usar dentro de uma transação)
    public boolean adicionar(Connection conn, String entidade, int idEntidade, String caminho) throws SQLException {
        String sql = "INSERT INTO imagens (entidade, id_entidade, caminho) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, entidade);
            ps.setInt(2, idEntidade);
            ps.setString(3, caminho);
            return ps.executeUpdate() > 0;
        }
    }

    public List<String> listar(String entidade, int idEntidade) {
        List<String> caminhos = new ArrayList<>();
        String sql = "SELECT caminho FROM imagens WHERE entidade = ? AND id_entidade = ? ORDER BY id_imagem";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, entidade);
            ps.setInt(2, idEntidade);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) caminhos.add(rs.getString("caminho"));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar imagens: " + e.getMessage());
        }
        return caminhos;
    }

    public boolean remover(int idImagem) {
        String sql = "DELETE FROM imagens WHERE id_imagem = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idImagem);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao remover imagem: " + e.getMessage());
            return false;
        }
    }

    public void removerTodas(String entidade, int idEntidade) {
        String sql = "DELETE FROM imagens WHERE entidade = ? AND id_entidade = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, entidade);
            ps.setInt(2, idEntidade);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao remover imagens: " + e.getMessage());
        }
    }
}