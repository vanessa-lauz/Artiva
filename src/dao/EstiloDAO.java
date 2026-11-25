package dao;

import database.Conexao;
import model.Autor;
import model.Estilo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EstiloDAO {
    public List<Estilo> listarEstilos() {
        List<Estilo> estilos = new ArrayList<>();
        String sql = "SELECT id_estilo, nome, descricao, nivel_dificuldade, imagem "
                + "FROM estilos";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {
            while (resultado.next()) {
                Estilo estilo = new Estilo(resultado.getInt("id_estilo"), resultado.getString("nome"), resultado.getString("descricao"), resultado.getString("imagem"));
                estilo.setNivelDificuldade(resultado.getString("nivel_dificuldade"));
                estilos.add(estilo);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar estilos:");
            System.out.println(e.getMessage());
        }
        return estilos;
    }
    public Estilo buscarPorId(int idEstilo) {
        String sql = "SELECT id_estilo, nome, descricao, imagem "
                + "FROM estilos WHERE id_estilo = ?";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idEstilo);
            try (ResultSet r = stmt.executeQuery()) {
                if (r.next()) {
                    return new Estilo(
                            r.getInt("id_estilo"),
                            r.getString("nome"),
                            r.getString("descricao"),
                            r.getString("imagem")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar autor:");
            System.out.println(e.getMessage());
        }
        return null;
    }
    public List<Estilo> listarPorNivel(String nivel) {
        List<Estilo> lista = new ArrayList<>();
        String sql = "SELECT * FROM estilos WHERE nivel_dificuldade = ?";

        try (Connection conn = Conexao.conectar();// o mesmo que o AutorDAO usa
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nivel);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Estilo estilo = new Estilo(
                        rs.getInt("id_estilo"),
                        rs.getString("nome"),
                        rs.getString("descricao"),
                        rs.getString("imagem")
                );
                estilo.setNivelDificuldade(rs.getString("nivel_dificuldade"));
                lista.add(estilo);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;   // lista vazia se não achar
    }
}
