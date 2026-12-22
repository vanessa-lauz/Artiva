package controllers;

import dao.sessaoUsuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import util.trocaTela;

import java.util.Optional;

public class configuracoesController {

    @FXML
    private void sairDaSessao(ActionEvent event) {
        Scene cena = ((Node) event.getSource()).getScene();

        ButtonType botaoSair = new ButtonType("Sair", ButtonBar.ButtonData.OK_DONE);
        ButtonType botaoCancelar = new ButtonType("Cancelar", ButtonBar.ButtonData.CANCEL_CLOSE);

        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION,
                "Você irá sair da sessão e precisará criar uma nova.",
                botaoSair, botaoCancelar);
        confirmacao.setTitle("Sair da conta");
        confirmacao.setHeaderText("Deseja realmente sair da sua sessão?");
        confirmacao.initOwner(cena.getWindow());

        Optional<ButtonType> resultado = confirmacao.showAndWait();
        if (resultado.isPresent() && resultado.get() == botaoSair) {
            sessaoUsuario.logout();
            trocaTela.<Object>trocarTela(cena, "/telasFXML/telaCadastro.fxml", null);
        }
    }
}