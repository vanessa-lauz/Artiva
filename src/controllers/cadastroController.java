package controllers;
import dao.sessaoUsuario;
import dao.UsuarioDAO;
import model.Usuario;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class cadastroController {
    private Stage stage;
    @FXML
    private TextField campoNome;

    private String nivelSelecionado;

    @FXML
    private void selecionarIniciante() {
        nivelSelecionado = "INICIANTE";
    }

    @FXML
    private void selecionarIntermediario() {
        nivelSelecionado = "INTERMEDIARIO";
    }

    @FXML
    private void selecionarAvancado() {
        nivelSelecionado = "AVANÇADO";
    }

    @FXML
    private void continuar(javafx.event.ActionEvent event) {

        if (campoNome.getText().isEmpty() || nivelSelecionado == null) {

            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Atenção");
            alerta.setHeaderText("Dados incompletos");
            alerta.setContentText("Digite seu nome e selecione seu nível.");
            alerta.showAndWait();

        } else {
            Usuario usuario = new Usuario(
                    campoNome.getText(),
                    nivelSelecionado
            );

            UsuarioDAO dao = new UsuarioDAO();
            dao.inserir(usuario);

            sessaoUsuario.setUsuarioAtual(usuario);

            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();

            try {
                javafx.fxml.FXMLLoader loader =
                        new javafx.fxml.FXMLLoader(getClass().getResource("/telasFXML/telaInicial.fxml"));

                javafx.scene.Scene scene = new javafx.scene.Scene(loader.load());

                stage.setScene(scene);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    }