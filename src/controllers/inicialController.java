package controllers;

import dao.AutorDAO;
import dao.EstiloDAO;
import dao.MaterialDAO;
import javafx.fxml.FXML;//conecta controller ao fxml. permite que o FXMLLoader coisas q podem ser acessados pelo arquivo FXML.
import javafx.fxml.FXMLLoader;//carrega um arquivo .fxml.
import javafx.scene.Node;//classe base dos elementos de javafx(imageview, label, button)
import javafx.scene.Parent;
import javafx.scene.Scene;//scene é a tela/janela mostrada
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;//conteúdo dentro da tela/janela
import javafx.event.ActionEvent;//evento q aconteceu=botão clicado

import dao.ObraDAO;
import model.Autor;
import model.Estilo;
import model.Material;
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
        abrirAutor(event, 1); // id 1 no banco: Claude Monet
    }
    @FXML
    private void abrirDestaque5(ActionEvent event) {
        abrirEstilo(event, 2);
    }


    @FXML
    private void abrirDestaque7(ActionEvent event) {
        abrirMaterial(event, 1);
    }
    // UM metodo só abre a tela de qualquer autor: recebe o evento e o id do autor
    private void abrirAutor(ActionEvent event, int idAutor) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        try {
            Autor autor = new AutorDAO().buscarPorId(idAutor); // busca o autor NO BANCO
            if (autor == null) {
                System.out.println("Autor " + idAutor + " não encontrado no banco.");
                return;
            }
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaAutor.fxml"));
            Scene scene = new Scene(loader.load());
            autorController controller = loader.getController();
            controller.setAutor(autor); // entrega o autor para ele preencher a tela
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void abrirEstilo(ActionEvent event, int idEstilo) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        try {
            Estilo estilo = new EstiloDAO().buscarPorId(idEstilo); // busca o autor NO BANCO
            if (estilo == null) {
                System.out.println(idEstilo + " não encontrado no banco.");
                return;
            }
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaEstilo.fxml"));
            Scene scene = new Scene(loader.load());
            estiloController controller = loader.getController();
            controller.setEstilo(estilo);
            //controller.setOrigemRetorno("explorar");//VARIAVEL auxiliar pra troca de telas no metodo do autorcontroller
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

        private void abrirMaterial(ActionEvent event, int idMaterial) {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            try {
                Material material = new MaterialDAO().buscarPorId(idMaterial); // busca material no banco
                if (material == null) {
                    System.out.println(idMaterial + " não encontrado no banco.");
                    return;
                }
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaMaterial.fxml"));
                Scene scene = new Scene(loader.load());
                materialController controller = loader.getController();
                controller.prepararTela(material);
                //controller.setOrigemRetorno("explorar");//VARIAVEL auxiliar pra troca de telas no metodo do autorcontroller
                stage.setScene(scene);
            } catch (Exception e) {
                e.printStackTrace();
            }
    }
}