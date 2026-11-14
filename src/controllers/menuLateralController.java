package controllers;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import java.util.List;

public class menuLateralController {
    @FXML private Button btnInicio;
    @FXML private Button btnExplorar;
    @FXML private Button btnAprender;
    @FXML private Button btnFavoritos;
    @FXML private Button btnEstilos;
    @FXML private Button btnTecnicas;
    @FXML private Button btnConfiguracoes;
    private void destacarBotao(Button botaoAtivo) {
        System.out.println("Botão selecionado: " + botaoAtivo.getText());
        List<Button>botoes=List.of(btnInicio, btnExplorar, btnAprender, btnFavoritos, btnEstilos);
        for(Button x:botoes){//Para cada botão da lista, remove a classe de destaque
            x.getStyleClass().remove("menu-ativo");
            if (!x.getStyleClass().contains("menu-botao")) {
                x.getStyleClass().add("menu-botao");
            }
        }
        botaoAtivo.getStyleClass().add("menu-ativo");
        System.out.println("Classes do botão: " + botaoAtivo.getStyleClass());
    }
    public void definirBotaoAtivo(String nomeBotao) {
        System.out.println("Botão ativo solicitado: " + nomeBotao);
        switch (nomeBotao) {
            case "inicio":
                destacarBotao(btnInicio);
                break;
            case "explorar":
                destacarBotao(btnExplorar);
                break;
            case "aprender":
                destacarBotao(btnAprender);
                break;
            case "favoritos":
                destacarBotao(btnFavoritos);
                break;
            case "estilos":
                destacarBotao(btnEstilos);
                break;
            case "tecnicas":
                destacarBotao(btnTecnicas);
                break;
            case "configuracoes":
                destacarBotao(btnConfiguracoes);
                break;
        }
    }
    @FXML
    private void btnInicio(ActionEvent event){
        Stage stage=(Stage) ((Node)event.getSource()).getScene().getWindow();// Obtém a janela atual do programa
        try{//Carrega o arquivo FXML da tela Explorar
            FXMLLoader loader=new FXMLLoader(getClass().getResource("/telasFXML/telaInicial.fxml"));
            Scene telaNova=new Scene(loader.load());// Cria uma nova Scene com o conteúdo carregado do FXML
            telaNova.getStylesheets().add(getClass().getResource("/resources/style.css").toExternalForm());
            menuLateralController menu=(menuLateralController) loader.getNamespace().get("menuLateralController");
            menu.definirBotaoAtivo("inicio");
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
            Scene telaNova = new Scene(loader.load());// Cria uma nova Scene com o conteúdo carregado do FXML
            telaNova.getStylesheets().add(getClass().getResource("/resources/style.css").toExternalForm());
            menuLateralController menu=(menuLateralController) loader.getNamespace().get("menuLateralController");
            menu.definirBotaoAtivo("explorar");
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
            telaNova.getStylesheets().add(getClass().getResource("/resources/style.css").toExternalForm());
            menuLateralController menu=(menuLateralController) loader.getNamespace().get("menuLateralController");
            menu.definirBotaoAtivo("aprender");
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
            telaNova.getStylesheets().add(getClass().getResource("/resources/style.css").toExternalForm());
            menuLateralController menu=(menuLateralController) loader.getNamespace().get("menuLateralController");
            menu.definirBotaoAtivo("favoritos");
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
        telaNova.getStylesheets().add(getClass().getResource("/resources/style.css").toExternalForm());
        menuLateralController menu=(menuLateralController) loader.getNamespace().get("menuLateralController");
        menu.definirBotaoAtivo("estilos");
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
        telaNova.getStylesheets().add(getClass().getResource("/resources/style.css").toExternalForm());
        menuLateralController menu=(menuLateralController) loader.getNamespace().get("menuLateralController");
        menu.definirBotaoAtivo("tecnicas");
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
        telaNova.getStylesheets().add(getClass().getResource("/resources/style.css").toExternalForm());
        menuLateralController menu=(menuLateralController) loader.getNamespace().get("menuLateralController");
        menu.definirBotaoAtivo("configuracoes");
        stage.setScene(telaNova);
    } catch (Exception e){
        e.printStackTrace();
    }
}
@FXML
    private void btnDesligar(ActionEvent event){
        System.exit(0);
}
}
