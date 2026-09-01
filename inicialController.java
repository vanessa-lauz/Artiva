package SoftwarePOO;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class inicialController {

    @FXML
    private void sair(ActionEvent event) {

        // Encerra completamente a sessão
        sessaoUsuario.logout();

        abrirCadastro(event);
    }

    @FXML
    private void voltar(ActionEvent event) {

        // Apenas retorna para a tela de cadastro
        abrirCadastro(event);
    }

    private void abrirCadastro(ActionEvent event) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("telaCadastro.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene()
                    .getWindow();

            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
