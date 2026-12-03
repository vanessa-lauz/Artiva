package dao;

import database.Conexao;
import util.daoUtil;
import model.Obra;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ObraDAO {
    String sqlPegaDados="SELECT o.id_obra, o.nome, o.descricao, o.ano, o.imagem, o.dificuldade, o.id_autor, o.id_estilo, o.id_tecnica, "
            + "a.nome AS nomeAutor, e.nome AS nomeEstilo, t.nome AS nomeTecnica "
            + "FROM obras o "
            + "LEFT JOIN autores a ON o.id_autor = a.id_autor "
            + "LEFT JOIN estilos e ON o.id_estilo = e.id_estilo "
            + "LEFT JOIN tecnicas t ON o.id_tecnica = t.id_tecnica ";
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
                Obra obra = pegaObra(resultado);

                System.out.println(
                        "ID: " + obra.getIdObra()
                                + " | NOME: " + obra.getNome()
                                + " | ANO: " + obra.getAno()
                                + " | IMAGEM: " + obra.getImagem()
                );

                obras.add(obra);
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

    public boolean criar(String nome, String descricao, String ano, String dificuldade,
                         Integer idAutor, Integer idTecnica, Integer idEstilo, List<String> imagens) {
        String sql = "INSERT INTO obras (nome, descricao, ano, imagem, dificuldade, id_autor, id_tecnica, id_estilo) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        String capa = (imagens == null || imagens.isEmpty()) ? null : imagens.get(0);

        try (Connection conn = Conexao.conectar()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, nome);
                ps.setString(2, daoUtil.vazioParaNull(descricao));
                ps.setString(3, daoUtil.vazioParaNull(ano));
                ps.setString(4, capa);
                ps.setString(5, daoUtil.vazioParaNull(dificuldade));
                daoUtil.setIntOuNull(ps, 6, idAutor);
                daoUtil.setIntOuNull(ps, 7, idTecnica);
                daoUtil.setIntOuNull(ps, 8, idEstilo);
                ps.executeUpdate();

                int idObra;
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    rs.next();
                    idObra = rs.getInt(1);
                }
                if (imagens != null) {
                    ImagemDAO imagemDAO = new ImagemDAO();
                    for (String caminho : imagens) {
                        imagemDAO.adicionar(conn, "OBRA", idObra, caminho);
                    }
                }
                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                System.out.println("Erro ao criar obra: " + e.getMessage());
                return false;
            }
        } catch (SQLException e) {
            System.out.println("Erro de conexão ao criar obra: " + e.getMessage());
            return false;
        }
    }

    public List<Obra> listarPorTecnica(int idTecnica) {
        List<Obra> obras = new ArrayList<>();
        String sql = sqlPegaDados + "WHERE o.id_tecnica=?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idTecnica);

            try (ResultSet resultado = stmt.executeQuery()) {
                while (resultado.next()) {
                    obras.add(pegaObra(resultado));
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar obras da técnica:");
            System.out.println(e.getMessage());
        }

        return obras;
    }

    public List<String> listarImagens(int idObra) {
        return new ImagemDAO().listar("OBRA", idObra);
    }

    public boolean editar(int idObra, String nome, String descricao, String ano, String dificuldade,
                          Integer idAutor, Integer idTecnica, Integer idEstilo, List<String> imagens) {
        String sql = "UPDATE obras SET nome = ?, descricao = ?, ano = ?, imagem = ?, dificuldade = ?, "
                + "id_autor = ?, id_tecnica = ?, id_estilo = ? WHERE id_obra = ?";
        String sqlApagaImagens = "DELETE FROM imagens WHERE entidade = 'OBRA' AND id_entidade = ?";
        String capa = (imagens == null || imagens.isEmpty()) ? null : imagens.get(0);

        try (Connection conn = Conexao.conectar()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 PreparedStatement apaga = conn.prepareStatement(sqlApagaImagens)) {
                ps.setString(1, nome);
                ps.setString(2, daoUtil.vazioParaNull(descricao));
                ps.setString(3, daoUtil.vazioParaNull(ano));
                ps.setString(4, capa);
                ps.setString(5, daoUtil.vazioParaNull(dificuldade));
                daoUtil.setIntOuNull(ps, 6, idAutor);
                daoUtil.setIntOuNull(ps, 7, idTecnica);
                daoUtil.setIntOuNull(ps, 8, idEstilo);
                ps.setInt(9, idObra);
                ps.executeUpdate();

                apaga.setInt(1, idObra);
                apaga.executeUpdate();

                if (imagens != null) {
                    ImagemDAO imagemDAO = new ImagemDAO();
                    for (String caminho : imagens) {
                        imagemDAO.adicionar(conn, "OBRA", idObra, caminho);
                    }
                }
                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                System.out.println("Erro ao editar obra: " + e.getMessage());
                return false;
            }
        } catch (SQLException e) {
            System.out.println("Erro de conexão ao editar obra: " + e.getMessage());
            return false;
        }
    }

    public boolean deletar(int idObra) {
        String sql = "DELETE FROM obras WHERE id_obra = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idObra);
            boolean apagou = ps.executeUpdate() > 0;
            if (apagou) new ImagemDAO().removerTodas("OBRA", idObra);
            return apagou;
        } catch (SQLException e) {
            System.out.println("Erro ao deletar obra: " + e.getMessage());
            return false;
        }
    }
}