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
    public List<Obra> listarTodas() {
        List<Obra> obras = new ArrayList<>();
        String sql = "SELECT id_obra, nome, descricao, autor, caminho_imagem "
                + "FROM obras";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {
            while (resultado.next()) {
                Obra obra = new Obra(
                        resultado.getInt("id_obra"),
                        resultado.getString("nome"),
                        resultado.getString("descricao"),
                        resultado.getString("autor"),
                        resultado.getString("caminho_imagem")
                );
                obras.add(obra);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar obras:");
            System.out.println(e.getMessage());
        }
        return obras;
    }
}