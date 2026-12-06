package dao;

import database.Conexao;
import model.Autor;
import model.Estilo;
import util.daoUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EstiloDAO {
    private static final String COLUNAS =
            "id_estilo, nome, descricao, periodo, nivel_dificuldade, imagem";

    private Estilo montarEstilo(ResultSet rs) throws SQLException {
        return new Estilo(
                rs.getInt("id_estilo"),
                rs.getString("nome"),
                rs.getString("descricao"),
                rs.getString("periodo"),
                rs.getString("imagem"),
                rs.getString("nivel_dificuldade"));
    }

    public List<Estilo> listarTodos() {
        List<Estilo> estilos = new ArrayList<>();
        String sql = "SELECT id_estilo, nome, descricao, periodo, nivel_dificuldade, imagem FROM estilos";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {
            while (resultado.next()) {
                Estilo estilo = new Estilo(
                        resultado.getInt("id_estilo"),
                        resultado.getString("nome"),
                        resultado.getString("descricao"),
                        resultado.getString("periodo"),
                        resultado.getString("nivel_dificuldade"),
                        resultado.getString("imagem")
                );
                estilos.add(estilo);   // fora do laço dos estilos, uma vez por autor
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar autores:");
            System.out.println(e.getMessage());
        }
        return estilos;
    }

    public List<Estilo> listarEstilos() {
        List<Estilo> estilos = new ArrayList<>();
        String sql = "SELECT " + COLUNAS + " FROM estilos";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                estilos.add(montarEstilo(rs));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar estilos: " + e.getMessage());
        }
        return estilos;
    }

    public Estilo buscarPorId(int idEstilo) {
        String sql = "SELECT " + COLUNAS + " FROM estilos WHERE id_estilo = ?";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idEstilo);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return montarEstilo(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar estilo por id: " + e.getMessage());
        }
        return null;
    }

    public List<Estilo> listarPorNivel(String nivel) {
        List<Estilo> lista = new ArrayList<>();
        String sql = "SELECT " + COLUNAS + " FROM estilos WHERE nivel_dificuldade = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nivel);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(montarEstilo(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar estilos por nível: " + e.getMessage());
        }
        return lista;
    }

    public boolean criar(Estilo estilo) {
        String sql = "INSERT INTO estilos (nome, descricao, periodo, nivel_dificuldade, imagem) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, estilo.getNome());
            ps.setString(2, daoUtil.vazioParaNull(estilo.getDescricao()));
            ps.setString(3, daoUtil.vazioParaNull(estilo.getPeriodo()));
            ps.setString(4, daoUtil.vazioParaNull(estilo.getNivelDificuldade()));
            ps.setString(5, daoUtil.vazioParaNull(estilo.getImagem()));
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao criar estilo: " + e.getMessage());
            return false;
        }
    }

    public boolean editar(Estilo estilo) {
        String sql = "UPDATE estilos SET nome = ?, descricao = ?, periodo = ?, nivel_dificuldade = ?, imagem = ? WHERE id_estilo = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, estilo.getNome());
            ps.setString(2, daoUtil.vazioParaNull(estilo.getDescricao()));
            ps.setString(3, daoUtil.vazioParaNull(estilo.getPeriodo()));
            ps.setString(4, daoUtil.vazioParaNull(estilo.getNivelDificuldade()));
            ps.setString(5, daoUtil.vazioParaNull(estilo.getImagem()));
            ps.setInt(6, estilo.getIdEstilo());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao editar estilo: " + e.getMessage());
            return false;
        }
    }

    public boolean deletar(int idEstilo) {
        String sql = "DELETE FROM estilos WHERE id_estilo = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEstilo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao deletar estilo: " + e.getMessage());
            return false;
        }
    }
}