package SoftwarePOO;

import SoftwarePOO.model.Usuario;
import SoftwarePOO.dao.UsuarioDAO;
import java.io.*;

public class sessaoUsuario {
    private static Usuario usuarioAtual = null;
    private static final String ARQUIVO_SESSAO = "sessao.txt";

    static {
        carregarSessao();
    }

    public static void setUsuarioAtual(Usuario usuario) {
        usuarioAtual = usuario;
        salvarSessao();
    }

    public static Usuario getUsuarioAtual() {
        return usuarioAtual;
    }

    public static boolean temUsuarioLogado() {
        return usuarioAtual != null;
    }

    public static void logout() {
        usuarioAtual = null;
        deletarSessao();
    }

    private static void salvarSessao() {
        try (FileWriter writer = new FileWriter(ARQUIVO_SESSAO)) {
            if (usuarioAtual != null) {
                writer.write(usuarioAtual.getIdUsuario() + "," +
                        usuarioAtual.getNome() + "," +
                        usuarioAtual.getNivel());
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar sessão: " + e.getMessage());
        }
    }

    private static void carregarSessao() {
        File arquivo = new File(ARQUIVO_SESSAO);
        if (!arquivo.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO_SESSAO))) {
            String linha = reader.readLine();
            if (linha != null && !linha.isEmpty()) {
                String[] dados = linha.split(",");
                if (dados.length == 3) {
                    usuarioAtual = new Usuario(
                            Integer.parseInt(dados[0]),
                            dados[1],
                            dados[2]
                    );
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao carregar sessão: " + e.getMessage());
        }
    }

    private static void deletarSessao() {
        File arquivo = new File(ARQUIVO_SESSAO);
        if (arquivo.exists()) {
            arquivo.delete();
        }
    }
}