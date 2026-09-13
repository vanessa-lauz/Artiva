package SoftwarePOO;
import javafx.fxml.FXML;//conecta controller ao fxml. permite que o FXMLLoader coisas q podem ser acessados pelo arquivo FXML.
import javafx.fxml.FXMLLoader;//carrega um arquivo .fxml.
import javafx.scene.Node;//classe base dos elementos de javafx(imageview, label, button)
import javafx.scene.Scene;//scene é a tela/janela mostrada
import javafx.stage.Stage;//conteúdo dentro da tela/janela
import javafx.event.ActionEvent;//evento q aconteceu=botão clicado
public class inicialController {
    @FXML
    private void abrirDestaque1(ActionEvent event) {//getSource=pega o objeto q causou o evento(pintura destaque/botao)
        Stage stage=(Stage)((Node)event.getSource()).getScene().getWindow();//pega Scene onde ta o botao e janela
        try {//tenta fazer a troca de tela/carregar nova tela .fxml
            FXMLLoader loader = new FXMLLoader(getClass().getResource("destaque1.fxml"));
            Scene scene=new Scene(loader.load());//carrega o destaque1.fxml e cria uma scene com ele
            stage.setScene(scene);//troca pra tela nova. stage é a tela antiga
        } catch (Exception e) {//pega erro de exceção
            e.printStackTrace();
        }
    }
}