package controllers;

import javafx.fxml.FXML;//conecta controller ao fxml. permite que o FXMLLoader coisas q podem ser acessados pelo arquivo FXML.
import javafx.fxml.FXMLLoader;//carrega um arquivo .fxml.
import javafx.scene.Node;//classe base dos elementos de javafx(imageview, label, button)
import javafx.scene.Parent;
import javafx.scene.Scene;//scene é a tela/janela mostrada
import javafx.stage.Stage;//conteúdo dentro da tela/janela
import javafx.event.ActionEvent;//evento q aconteceu=botão clicado

import dao.ObraDAO;
import model.Obra;

import java.io.IOException;

public class inicialController {
    @FXML
    private menuLateralController menuLateralController;
    @FXML
    public void initialize() {
        System.out.println(menuLateralController);
        if (menuLateralController != null) {
            menuLateralController.definirBotaoAtivo("inicio");
        }
    }
    private void definirMenuAtivo() {
        FXMLLoader loaderMenu = new FXMLLoader(getClass().getResource("/telasFXML/menuLateral.fxml"));
        try {
            Parent menu = loaderMenu.load();
            menuLateralController controllerMenu =loaderMenu.getController();
            controllerMenu.definirBotaoAtivo("inicio");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    // UM metodo só abre a tela de qualquer obra: recebe o evento e o id da obra
    private void abrirObra(ActionEvent event, int idObra) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaObra.fxml"));
            Scene scene = new Scene(loader.load());
            obraController controller = loader.getController(); // pega o controller da tela carregada
            Obra obra = new ObraDAO().buscarObraID(idObra);       // busca a obra NO BANCO
            if (obra == null) {
                System.out.println("Obra " + idObra + " não encontrada no banco.");
                return;
            }
            controller.setObra(obra); // entrega a obra para ele preencher a tela
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // Os 3 métodos abaixo continuam com o MESMO nome, então o telaInicial.fxml não precisa mudar
    @FXML
    private void abrirDestaque1(ActionEvent event) {
        abrirObra(event, 1); // id 1 no banco: Impressão, Nascer do Sol
    }
    @FXML
    private void abrirDestaque2(ActionEvent event) {
        abrirObra(event, 2); // id 2 no banco: A Noite Estrelada
    }
    @FXML
    private void abrirDestaque3(ActionEvent event) {
        abrirObra(event, 3); // id 3 no banco: O Grito
    }
    @FXML
    private void abrirDestaque4(ActionEvent event) {
        Stage stage=(Stage)((Node)event.getSource()).getScene().getWindow();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/destaque4.fxml"));
            Scene scene = new Scene(loader.load());
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}