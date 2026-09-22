package controllers;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
public class destaque1Controller {
    @FXML
    private void voltarTelaInicial(ActionEvent event){
        Stage stage=(Stage)((Node)event.getSource()).getScene().getWindow();
        try{
            System.out.println("clicou no botao");
            FXMLLoader loader=new FXMLLoader(getClass().getResource("/telasFXML/telaInicial.fxml"));
            Scene scene=new Scene(loader.load());
            stage.setScene(scene);
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
