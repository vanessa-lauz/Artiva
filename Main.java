package SoftwarePOO;

import SoftwarePOO.database.criacaoBanco;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        criacaoBanco.criarTabelasSeNaoExistem();
        stage.setTitle("Artiva");

        try {

            FXMLLoader loader;

            if (sessaoUsuario.temUsuarioLogado()) {

                loader = new FXMLLoader(
                        getClass().getResource("telaInicial.fxml")
                );

            } else {

                loader = new FXMLLoader(
                        getClass().getResource("telaCadastro.fxml")
                );
            }

            Scene scene = new Scene(loader.load());
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}