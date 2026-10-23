package controllers;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class menuLateralController {
    @FXML
    private void btnInicio(ActionEvent event){
        Stage stage=(Stage) ((Node)event.getSource()).getScene().getWindow();// Obtém a janela atual do programa
        try{//Carrega o arquivo FXML da tela Explorar
            FXMLLoader loader=new FXMLLoader(getClass().getResource("/telasFXML/telaInicial.fxml"));
            Scene telaNova=new Scene(loader.load());// Cria uma nova Scene com o conteúdo carregado do FXML
            stage.setScene(telaNova);// Exibe a nova Scene na janela atual
        } catch (Exception e){// Exibe os detalhes do erro caso o carregamento falhe
            e.printStackTrace();
        }
    }
    @FXML
    private void btnExplorar(ActionEvent event){
        Stage stage=(Stage) ((Node)event.getSource()).getScene().getWindow();// Obtém a janela atual do programa
        try{//Carrega o arquivo FXML da tela Explorar
            FXMLLoader loader=new FXMLLoader(getClass().getResource("/telasFXML/telaExplorar.fxml"));
            Scene telaNova=new Scene(loader.load());// Cria uma nova Scene com o conteúdo carregado do FXML
            stage.setScene(telaNova);// Exibe a nova Scene na janela atual
        } catch (Exception e){// Exibe os detalhes do erro caso o carregamento falhe
            e.printStackTrace();
        }
    }
    @FXML
    private void btnAprender(ActionEvent event){
        Stage stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
        try{
            FXMLLoader loader=new FXMLLoader(getClass().getResource("/telasFXML/telaAprender.fxml"));
            Scene telaNova=new Scene(loader.load());
            stage.setScene(telaNova);
        } catch (Exception e){
            e.printStackTrace();
        }
    }
    @FXML
    private void btnFavoritos(ActionEvent event){
        Stage stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
        try{
            FXMLLoader loader=new FXMLLoader(getClass().getResource("/telasFXML/telaFavoritos.fxml"));
            Scene telaNova=new Scene(loader.load());
            stage.setScene(telaNova);
        } catch (Exception e){
            e.printStackTrace();
        }
}
@FXML
    private void btnEstilos(ActionEvent event){
    Stage stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
    try{
        FXMLLoader loader=new FXMLLoader(getClass().getResource("/telasFXML/telaEstilos.fxml"));
        Scene telaNova=new Scene(loader.load());
        stage.setScene(telaNova);
    } catch (Exception e){
        e.printStackTrace();
    }
}
@FXML
    private void btnTecnicas(ActionEvent event){
    Stage stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
    try{
        FXMLLoader loader=new FXMLLoader(getClass().getResource("/telasFXML/telaTecnicas.fxml"));
        Scene telaNova=new Scene(loader.load());
        stage.setScene(telaNova);
    } catch (Exception e){
        e.printStackTrace();
    }
}
@FXML
    private void btnConfiguracoes(ActionEvent event){
    Stage stage=(Stage) ((Node)event.getSource()).getScene().getWindow();
    try{
        FXMLLoader loader=new FXMLLoader(getClass().getResource("/telasFXML/telaConfiguracoes.fxml"));
        Scene telaNova=new Scene(loader.load());
        stage.setScene(telaNova);
    } catch (Exception e){
        e.printStackTrace();
    }
}
}
