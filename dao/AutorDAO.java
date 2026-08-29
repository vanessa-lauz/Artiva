package br.com.artiva.dao;

import br.com.artiva.database.Conexao;
import br.com.artiva.model.Autor;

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

                autores.add(autor);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar autores:");
            System.out.println(e.getMessage());
        }

        return autores;
    }
}