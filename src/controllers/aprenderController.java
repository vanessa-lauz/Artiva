package controllers;

import dao.EstiloDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Region;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import model.Estilo;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class aprenderController {
    private static final int POR_PAGINA = 3;
    @FXML private ImageView estiloPreview;
    @FXML private ImageView estiloPreview1;
    @FXML private ImageView estiloPreview2;
    @FXML private Label nomeEstilo;
    @FXML private Label nomeEstilo2;
    @FXML private Label nomeEstilo3;

    private List<Estilo> estilos = new ArrayList<>();
    private int paginaAtual = 0;

    public void setNivel(String nivel) {
        System.out.println("Nível recebido: [" + nivel + "]");
        estilos = new EstiloDAO().listarPorNivel(nivel);
        System.out.println("Estilos encontrados: " + estilos.size());
        paginaAtual = 0;
        mostrarPagina();
    }

    private void mostrarPagina() {
        ImageView[] imagens = { estiloPreview, estiloPreview1, estiloPreview2 };
        Label[] nomes = { nomeEstilo, nomeEstilo2, nomeEstilo3 };

        int inicio = paginaAtual * POR_PAGINA;
        System.out.println("estiloPreview  = " + estiloPreview);
        System.out.println("estiloPreview1 = " + estiloPreview1);
        System.out.println("estiloPreview2 = " + estiloPreview2);
        for (int i = 0; i < POR_PAGINA; i++) {
            int indice = inicio + i;
            if (indice < estilos.size()) {
                Estilo e = estilos.get(indice);
                nomes[i].setText(e.getNome());
                imagens[i].setImage(carregarImagem(e));
                // ESTILO PROVISÓRIO DO LABEL NOME
                nomes[i].setStyle("-fx-background-color: #F3E3CC; -fx-border-color: #E0C9A6;"
                        + "-fx-text-fill: #B8702E; -fx-font-family: 'Cormorant Garamond';"
                        + "-fx-font-size: 26; -fx-font-weight: bold; -fx-padding: 2 10 2 10;"
                        + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 5, 0, 0, 2);");
            } else {
                nomes[i].setText("");      // não há estilo para esta caixa
                imagens[i].setImage(null);
                System.out.println("sem imagem do estilo");
            }
        }

        //botaoAnterior.setDisable(paginaAtual == 0);
        //botaoProximo.setDisable(inicio + POR_PAGINA >= estilos.size());
    }

    private Image carregarImagem(Estilo e) {
        InputStream arquivo = getClass().getResourceAsStream("/resources/images/" + e.getImagem());
        if (arquivo == null) {
            System.out.println("Imagem não encontrada para o estilo '" + e.getNome() + "': " + e.getImagem());
            Image img = new Image(arquivo);
            System.out.println("Imagem de '" + e.getNome() + "' (" + e.getImagem() + "): erro=" + img.isError()
                    + ", tamanho=" + img.getWidth() + "x" + img.getHeight());
            return img;
        }
        return new Image(arquivo);
    }

    @FXML
    private void voltarTelaInicial(ActionEvent event) {//getSource=pega o objeto q causou o evento(pintura destaque/botao)
        Stage stage=(Stage)((Node)event.getSource()).getScene().getWindow();//pega Scene onde ta o botao e janela
        try {//tenta fazer a troca de tela/carregar nova tela .fxml
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaInicial.fxml"));
            Scene scene=new Scene(loader.load());//carrega a tela.fxml e cria uma scene com ele
            stage.setScene(scene);//troca pra tela nova. stage é a tela antiga
        } catch (Exception e) {//pega erro de exceção
            e.printStackTrace();
        }
    }
}
