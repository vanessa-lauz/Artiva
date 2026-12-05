import dao.AutorDAO;
import database.criacaoBanco;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import dao.sessaoUsuario;
import model.Autor;

public class Main extends Application {
    private void carregarFontes(){
        Font.loadFont(getClass().getResourceAsStream("/fonts/ViaodaLibre-Regular.ttf"), 20);
        Font.loadFont(getClass().getResourceAsStream("/fonts/CormorantGaramond-VariableFont_wght.ttf"), 20);
        Font.loadFont(getClass().getResourceAsStream("/fonts/OpenSans-VariableFont_wdth,wght.ttf"), 20);
    }
    @Override
    public void start(Stage stage) {
        //criacaoBanco.apagarBanco();
        criacaoBanco.criarTabelasSeNaoExistem();
        carregarFontes();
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