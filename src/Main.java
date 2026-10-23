import database.criacaoBanco;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import dao.sessaoUsuario;
public class Main extends Application {
    @Override
    public void start(Stage stage) {
        criacaoBanco.criarTabelasSeNaoExistem();
        stage.setTitle("Artiva");
        try {
            FXMLLoader loader;
            if (sessaoUsuario.temUsuarioLogado()) {
                loader = new FXMLLoader(getClass().getResource("/telasFXML/telaInicial.fxml"));
            } else {
                loader = new FXMLLoader(getClass().getResource("/telasFXML/telaCadastro.fxml"));
            }
            Scene scene = new Scene(loader.load());
            scene.getStylesheets().add(getClass().getResource("/resources/style.css").toExternalForm());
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