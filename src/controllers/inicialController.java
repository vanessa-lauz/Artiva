package controllers;

import javafx.fxml.FXML;//conecta controller ao fxml. permite que o FXMLLoader coisas q podem ser acessados pelo arquivo FXML.
import javafx.fxml.FXMLLoader;//carrega um arquivo .fxml.
import javafx.scene.Node;//classe base dos elementos de javafx(imageview, label, button)
import javafx.scene.Parent;
import javafx.scene.Scene;//scene é a tela/janela mostrada
import javafx.stage.Stage;//conteúdo dentro da tela/janela
import javafx.event.ActionEvent;//evento q aconteceu=botão clicado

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
    //=======TO DO:   EDITAR CONTROLLER DEPOIS PARA FAZER OVERLOADING========
    @FXML
    private void abrirDestaque1(ActionEvent event) {//getSource=pega o objeto q causou o evento(pintura destaque/botao)
        Stage stage=(Stage)((Node)event.getSource()).getScene().getWindow();//pega Scene onde ta o botao e janela
        try {//tenta fazer a troca de tela/carregar nova tela .fxml
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/destaque1.fxml"));
            Scene scene=new Scene(loader.load());//carrega o destaque1.fxml e cria uma scene com ele
            stage.setScene(scene);//troca pra tela nova. stage é a tela antiga
        } catch (Exception e) {//pega erro de exceção
            e.printStackTrace();
        }
    }
    @FXML
    private void abrirDestaque2(ActionEvent event) {
        Stage stage=(Stage)((Node)event.getSource()).getScene().getWindow();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/destaque2.fxml"));
            Scene scene = new Scene(loader.load());
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void abrirDestaque3(ActionEvent event) {
        Stage stage=(Stage)((Node)event.getSource()).getScene().getWindow();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/destaque3.fxml"));
            Scene scene = new Scene(loader.load());
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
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