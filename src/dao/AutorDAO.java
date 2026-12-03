package dao;

import util.daoUtil;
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
        String sql = "SELECT id_autor, nome, biografia, periodo, nacionalidade, imagem FROM autores";
        String sqlEstilos = "SELECT e.id_estilo, e.nome, e.descricao, e.periodo, e.imagem, "
                + "e.nivel_dificuldade, ae.principal "
                + "FROM autor_estilo ae "
                + "JOIN estilos e ON ae.id_estilo = e.id_estilo "
                + "WHERE ae.id_autor = ?";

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

                try (PreparedStatement stmtEstilos = conexao.prepareStatement(sqlEstilos)) {
                    stmtEstilos.setInt(1, autor.getIdAutor());
                    try (ResultSet rs = stmtEstilos.executeQuery()) {
                        while (rs.next()) {
                            Estilo estilo = new Estilo(
                                    rs.getInt("id_estilo"),
                                    rs.getString("nome"),
                                    rs.getString("descricao"),
                                    rs.getString("periodo"),
                                    rs.getString("imagem"),
                                    rs.getString("nivel_dificuldade")
                            );
                            if (rs.getBoolean("principal")) {
                                autor.setEstiloPrincipal(estilo);
                            } else {
                                autor.adicionarEstiloSecundario(estilo);
                            }
                        }
                    }
                }
                autores.add(autor);   // fora do laço dos estilos, uma vez por autor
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

    // CRIAR
    public boolean criar(Autor autor) {
        String sql = "INSERT INTO autores (nome, biografia, periodo, nacionalidade, imagem) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, autor.getNome());
            ps.setString(2, daoUtil.vazioParaNull(autor.getBiografia()));
            ps.setString(3, daoUtil.vazioParaNull(autor.getPeriodo()));
            ps.setString(4, daoUtil.vazioParaNull(autor.getNacionalidade()));
            ps.setString(5, daoUtil.vazioParaNull(autor.getImagem()));
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao criar autor: " + e.getMessage());
            return false;
        }
    }

    // EDITAR
    public boolean editar(Autor autor) {
        String sql = "UPDATE autores SET nome = ?, biografia = ?, periodo = ?, "
                + "nacionalidade = ?, imagem = ? WHERE id_autor = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, autor.getNome());
            ps.setString(2, daoUtil.vazioParaNull(autor.getBiografia()));
            ps.setString(3, daoUtil.vazioParaNull(autor.getPeriodo()));
            ps.setString(4, daoUtil.vazioParaNull(autor.getNacionalidade()));
            ps.setString(5, daoUtil.vazioParaNull(autor.getImagem()));
            ps.setInt(6, autor.getIdAutor());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao editar autor: " + e.getMessage());
            return false;
        }
    }

    // DELETAR
    public boolean deletar(int idAutor) {
        String sql = "DELETE FROM autores WHERE id_autor = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAutor);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao deletar autor: " + e.getMessage());
            return false;
        }
    }
}