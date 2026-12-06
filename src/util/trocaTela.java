package util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.io.IOException;
import java.util.function.Consumer;

public class trocaTela {

    // Troca a tela atual por outra. "configurar" recebe o controller da nova tela.
    public static <T> void trocarTela(Scene cena, String caminhoFxml, Consumer<T> configurar) {
        try {
            FXMLLoader loader = new FXMLLoader(trocaTela.class.getResource(caminhoFxml));
            System.out.println("URL FXML: " + trocaTela.class.getResource(caminhoFxml));
            Parent raiz = loader.load();
            System.out.println("Carregou FXML: " + raiz);
            if (configurar != null) configurar.accept(loader.getController());
            cena.setRoot(raiz);
            System.out.println("Trocou root na cena: " + cena);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}