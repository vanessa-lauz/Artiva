package util;

import javafx.scene.image.Image;
import javafx.stage.FileChooser;
import javafx.stage.Window;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

public class SeletorImagem {

    // Pasta (fora do .jar) onde as imagens novas são guardadas
    private static final Path PASTA_IMAGENS = Path.of("imagens");

    // Pasta dentro do projeto onde estão as imagens que você já tem (ajuste)
    private static final String PASTA_RESOURCES = "/resources/images/";

    private static FileChooser criarChooser(String titulo) {
        FileChooser fc = new FileChooser();
        fc.setTitle(titulo);
        fc.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Imagens", "*.png", "*.jpg", "*.jpeg"));
        return fc;
    }

    // Escolher VÁRIAS imagens. Devolve lista de nomes (vazia se cancelar).
    public static List<String> escolherVarias(Window janela) {
        List<String> nomes = new ArrayList<>();
        List<File> arquivos = criarChooser("Escolher imagens").showOpenMultipleDialog(janela);
        if (arquivos == null) return nomes;

        for (File arquivo : arquivos) {
            String nome = copiar(arquivo);
            if (nome != null) nomes.add(nome);
        }
        return nomes;
    }

    // Escolher UMA imagem (autor, estilo). Devolve o nome ou null se cancelar.
    public static String escolherUma(Window janela) {
        File arquivo = criarChooser("Escolher imagem").showOpenDialog(janela);
        return arquivo == null ? null : copiar(arquivo);
    }

    // Copia para a pasta de imagens com nome único e devolve esse nome
    private static String copiar(File origem) {
        try {
            Files.createDirectories(PASTA_IMAGENS);
            String nomeLimpo = origem.getName().replaceAll("[^a-zA-Z0-9._-]", "_");
            String nomeFinal = System.currentTimeMillis() + "_" + nomeLimpo;
            Files.copy(origem.toPath(), PASTA_IMAGENS.resolve(nomeFinal),
                    StandardCopyOption.REPLACE_EXISTING);
            return nomeFinal;
        } catch (IOException e) {
            System.out.println("Erro ao copiar imagem: " + e.getMessage());
            return null;
        }
    }

    // Carrega uma imagem pelo nome: primeiro na pasta externa, depois nos resources
    public static Image carregar(String nome) {
        if (nome == null || nome.isBlank()) return null;

        File externo = PASTA_IMAGENS.resolve(nome).toFile();
        if (externo.exists()) {
            return new Image(externo.toURI().toString());
        }
        InputStream is = SeletorImagem.class.getResourceAsStream(PASTA_RESOURCES + nome);
        if (is == null) {
            System.out.println("IMAGEM NÃO ACHADA: '" + nome + "' | pasta externa: "
                    + externo.getAbsolutePath() + " | resources: " + PASTA_RESOURCES + nome);
            return null;
        }
        return new Image(is);
    }
}