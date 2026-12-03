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
            Parent raiz = loader.load();
            if (configurar != null) configurar.accept(loader.getController());
            cena.setRoot(raiz);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}