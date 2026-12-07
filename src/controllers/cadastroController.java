package controllers;

import dao.UsuarioDAO;
import dao.sessaoUsuario;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import model.Usuario;
import util.trocaTela;

public class cadastroController {

    @FXML
    private TextField campoNome;

    @FXML
    private void continuar() {
        if (campoNome.getText().isBlank()) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Atenção");
            alerta.setHeaderText("Dados incompletos");
            alerta.setContentText("Digite seu nome.");
            alerta.showAndWait();
            return;
        }

        Usuario usuario = new Usuario(campoNome.getText().trim());
        UsuarioDAO dao = new UsuarioDAO();

        if (!dao.inserir(usuario)) {
            new Alert(Alert.AlertType.ERROR, "Não foi possível salvar o usuário.").show();
            return;
        }
        sessaoUsuario.setUsuarioAtual(usuario);
        Scene cena = campoNome.getScene();
        trocaTela.<autoavaliacaoController>trocarTela(cena, "/telasFXML/avaliacaoTela.fxml",
                ctrl -> ctrl.prepararAvaliacao(() -> irParaInicial(cena)));
    }

    private void irParaInicial(Scene cena) {
        try {
            Parent inicial = FXMLLoader.load(getClass().getResource("/telasFXML/telaInicial.fxml"));
            cena.setRoot(inicial);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}