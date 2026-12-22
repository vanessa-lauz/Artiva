package dao;
import model.Usuario;
import dao.UsuarioDAO;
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
        sessaoUsuario.deletarSessao();
    }

    private static void salvarSessao() {
        try (FileWriter writer = new FileWriter(ARQUIVO_SESSAO)) {
            if (usuarioAtual != null) {
                writer.write(usuarioAtual.getIdUsuario() + "," + usuarioAtual.getNome());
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
                String[] dados = linha.split(",", 2);
                if (dados.length == 2) {
                    usuarioAtual = new Usuario(Integer.parseInt(dados[0]), dados[1]);
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao carregar sessão: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Sessão inválida, ignorando: " + e.getMessage());
            usuarioAtual = null;
        }
    }
    private static void deletarSessao() {
        File arquivo = new File(ARQUIVO_SESSAO);
        if (arquivo.exists()) {
            arquivo.delete();
        }
    }
}