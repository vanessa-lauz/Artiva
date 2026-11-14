package controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import model.Autor;

// Controller da tela ÚNICA que serve para qualquer autor (telaAutor.fxml)
public class autorController {
    @FXML private Text textoNome;
    @FXML private Label labelNacionalidade;
    @FXML private Text textoBiografia;

    // quem abre a tela chama isso, passando o autor que veio do banco
    public void setAutor(Autor autor) {
        textoNome.setText(autor.getNome() + " (" + autor.getPeriodo() + ")");
        labelNacionalidade.setText(autor.getNacionalidade());
        textoBiografia.setText(autor.getBiografia());
    }

    @FXML
    private void voltarTelaInicial(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaInicial.fxml"));
            Scene scene = new Scene(loader.load());
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}