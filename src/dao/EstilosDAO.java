package dao;

import database.Conexao;
import model.Estilos;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EstilosDAO {
    public List<Estilos> listarTodos() {
        List<Estilos> estilos = new ArrayList<>();
        String sql = "SELECT id_estilo, nome, descricao, nivel_dificuldade "
                + "FROM estilos";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {
            while (resultado.next()) {
                Estilos estilo = new Estilos(resultado.getInt("id_estilo"), resultado.getString("nome"), resultado.getString("descricao"));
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
