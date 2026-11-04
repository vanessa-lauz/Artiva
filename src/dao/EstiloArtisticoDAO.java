package dao;

import database.Conexao;
import model.estiloArtistico;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EstiloArtisticoDAO {
    public List<estiloArtistico> listarTodos() {
        List<estiloArtistico> estilos = new ArrayList<>();
        String sql = "SELECT id_estilo, nome, descricao, nivel_dificuldade "
                + "FROM estilosArtisticos";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {
            while (resultado.next()) {
                estiloArtistico estilo = new estiloArtistico(resultado.getInt("id_estilo"), resultado.getString("nome"), resultado.getString("descricao"));
                estilo.setNivelDificuldade(resultado.getString("nivel_dificuldade"));
                estilos.add(estilo);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar estilos:");
            System.out.println(e.getMessage());
        }
        return estilos;
    }
}
