package dao;

import model.estiloArtistico;
import database.Conexao;
import model.Autor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AutorDAO {

    public List<Autor> listarTodos() {

        List<Autor> autores = new ArrayList<>();

        String sql = "SELECT id_autor, nome, biografia, periodo, nacionalidade "
                   + "FROM autores";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {
                Autor autor = new Autor(
                    resultado.getInt("id_autor"),
                    resultado.getString("nome"),
                    resultado.getString("biografia"),
                    resultado.getString("periodo"),
                    resultado.getString("nacionalidade")
                );
                String sqlEstilos = "SELECT e.id_estilo, e.nome, e.descricao, ae.principal "
                        + "FROM autor_estilo ae "
                        + "JOIN estilosArtisticos e ON ae.id_estilo = e.id_estilo "
                        + "WHERE ae.id_autor = ?";

                try (PreparedStatement stmtEstilos = conexao.prepareStatement(sqlEstilos)) {
                    stmtEstilos.setInt(1, autor.getIdAutor());
                    try (ResultSet resultadoEstilos = stmtEstilos.executeQuery()) {
                        while (resultadoEstilos.next()) {
                            estiloArtistico estilo = new estiloArtistico(
                                    resultadoEstilos.getInt("id_estilo"),
                                    resultadoEstilos.getString("nome"),
                                    resultadoEstilos.getString("descricao"));
                            if (resultadoEstilos.getBoolean("principal")) {
                                autor.setEstiloPrincipal(estilo);
                            } else {
                                autor.adicionarEstiloSecundario(estilo);
                            }
                        }
                        autores.add(autor);
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar autores:");
            System.out.println(e.getMessage());
        }

        return autores;
    }
}