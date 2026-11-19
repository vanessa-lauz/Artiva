package dao;

import database.Conexao;
import model.Obra;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ObraDAO {
    String sqlPegaDados="SELECT o.id_obra, o.nome, o.descricao, o.ano, o.imagem, o.dificuldade, o.id_autor, o.id_estilo, o.id_tecnica, "
            + "a.nome AS nomeAutor, e.nome AS nomeEstilo, t.nome AS nomeTecnica "
            + "FROM obras o "
            + "JOIN autores a ON o.id_autor = a.id_autor "
            + "JOIN estilos e ON o.id_estilo = e.id_estilo "
            + "JOIN tecnicas t ON o.id_tecnica = t.id_tecnica ";
    public Obra pegaObra(ResultSet resultado) throws SQLException {
        return new Obra(
                resultado.getInt("id_obra"),
                resultado.getString("nome"),
                resultado.getString("descricao"),
                resultado.getString("ano"),
                resultado.getString("imagem"),
                resultado.getString("dificuldade"),
                resultado.getInt("id_autor"),
                resultado.getString("nomeAutor"),
                resultado.getInt("id_estilo"),
                resultado.getString("nomeEstilo"),
                resultado.getInt("id_tecnica"),
                resultado.getString("nomeTecnica")
        );
    }
    public Obra buscarObraID(int idObra){
        String sql=sqlPegaDados+"WHERE o.id_obra=?";
        try(Connection conexao=Conexao.conectar();
            PreparedStatement stmt= conexao.prepareStatement(sql)){
            stmt.setInt(1, idObra);
            try (ResultSet resultado=stmt.executeQuery()){
                if (resultado.next()){
                    return pegaObra(resultado);
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar");
            System.out.println(e.getMessage());
        }
        return null;
    }
    public List<Obra> listarTodas() {
        List<Obra> obras = new ArrayList<>();
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sqlPegaDados);
             ResultSet resultado = stmt.executeQuery()) {
            while (resultado.next()) {
                obras.add(pegaObra(resultado));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar obras:");
            System.out.println(e.getMessage());
        }
        return obras;
    }
    public List<Obra> listarPorAutor(int idAutor) {
        List<Obra> obras = new ArrayList<>();
        String sql = sqlPegaDados + "WHERE o.id_autor=?";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idAutor);
            try (ResultSet resultado = stmt.executeQuery()) {
                while (resultado.next()) {
                    obras.add(pegaObra(resultado));
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar obras do autor:");
            System.out.println(e.getMessage());
        }
        return obras;
    }

    public List<Obra> listarPorEstilo(int idEstilo) {
        List<Obra> obras = new ArrayList<>();
        String sql = sqlPegaDados + "WHERE o.id_estilo=?";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idEstilo);
            try (ResultSet resultado = stmt.executeQuery()) {
                while (resultado.next()) {
                    obras.add(pegaObra(resultado));
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar obras do estilo:");
            System.out.println(e.getMessage());
        }
        return obras;
    }
}