package dao;

import model.Estilo;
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

        String sql = "SELECT id_autor, nome, biografia, periodo, nacionalidade, imagem "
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
                        resultado.getString("nacionalidade"),
                        resultado.getString("imagem")
                );
                String sqlEstilos = "SELECT e.id_estilo, e.nome, e.descricao, ae.principal "
                        + "FROM autor_estilo ae "
                        + "JOIN estilos e ON ae.id_estilo = e.id_estilo "
                        + "WHERE ae.id_autor = ?";

                try (PreparedStatement stmtEstilos = conexao.prepareStatement(sqlEstilos)) {
                    stmtEstilos.setInt(1, autor.getIdAutor());
                    try (ResultSet resultadoEstilos = stmtEstilos.executeQuery()) {
                        while (resultadoEstilos.next()) {
                            Estilo estilo = new Estilo(
                                    resultadoEstilos.getInt("id_estilo"),
                                    resultadoEstilos.getString("nome"),
                                    resultadoEstilos.getString("descricao"),
                                    resultadoEstilos.getString("imagem"));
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

    public Autor buscarPorId(int idAutor) {
        String sql = "SELECT id_autor, nome, biografia, periodo, nacionalidade, imagem "
                + "FROM autores WHERE id_autor = ?";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idAutor);
            try (ResultSet r = stmt.executeQuery()) {
                if (r.next()) {
                    return new Autor(
                            r.getInt("id_autor"),
                            r.getString("nome"),
                            r.getString("biografia"),
                            r.getString("periodo"),
                            r.getString("nacionalidade"),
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
    public List<Autor> listarAutores() {
        List<Autor> autores = new ArrayList<>();
        String sql = "SELECT id_autor, nome, biografia, periodo, nacionalidade, imagem FROM autores";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet r = stmt.executeQuery()) {
            while (r.next()) {
                autores.add(new Autor(
                        r.getInt("id_autor"),
                        r.getString("nome"),
                        r.getString("biografia"),
                        r.getString("periodo"),
                        r.getString("nacionalidade"),
                        r.getString("imagem")));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar autores:");
            System.out.println(e.getMessage());
        }
        return autores;
    }
}