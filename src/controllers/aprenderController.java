package controllers;

import dao.EstiloDAO;
import dao.LeituraDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Region;
import javafx.scene.text.TextAlignment;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.web.WebView;
import util.PlayerYoutube;
import javafx.stage.Stage;
import model.Estilo;
import util.SeletorImagem;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import model.Leitura;

public class aprenderController {
    /*private static final int POR_PAGINA = 3;
    @FXML private ImageView estiloPreview;
    @FXML private ImageView estiloPreview1;
    @FXML private ImageView estiloPreview2;
    @FXML private Label nomeEstilo;
    @FXML private Label nomeEstilo2;
    @FXML private Label nomeEstilo3;*/
    @FXML private Label tituloLeitura1, tituloLeitura2;
    @FXML private TextArea textoLeitura1, textoLeitura2;
   // private List<Estilo> estilos = new ArrayList<>();
    // int paginaAtual = 0;
    @FXML private Pane areaVideo, areaVideo2;
    @FXML private Button btnVerVideo, btnVerVideo2;
    private final LeituraDAO leituraDAO = new LeituraDAO();


    @FXML
    public void initialize() {
        String link = "https://www.youtube.com/watch?v=8cb1i5Eg05U";
        String id = "8cb1i5Eg05U";
        String link2= "https://www.youtube.com/watch?v=9OtAw4Fqlks";
        String id2 = "9OtAw4Fqlks";

        // miniatura do próprio YouTube
        ImageView miniatura = new ImageView(
                new Image("https://img.youtube.com/vi/" + id + "/hqdefault.jpg"));
        miniatura.setFitWidth(640);
        miniatura.setPreserveRatio(true);
        miniatura.setStyle("-fx-cursor: hand;");
        miniatura.setOnMouseClicked(e -> abrirNoNavegador(link));

        ImageView miniatura2 = new ImageView(
                new Image("https://img.youtube.com/vi/" + id2 + "/hqdefault.jpg"));
        miniatura2.setFitWidth(640);
        miniatura2.setPreserveRatio(true);
        miniatura2.setStyle("-fx-cursor: hand;");
        miniatura2.setOnMouseClicked(e -> abrirNoNavegador(link2));

        areaVideo.getChildren().setAll(miniatura);
        areaVideo2.getChildren().setAll(miniatura2);
        carregarLeituras();
    }

    @FXML
    void abrirLeitura1() {
        leituraController.abrir(tituloLeitura1.getScene(), 1);
    }

    @FXML
    void abrirLeitura2() {
        leituraController.abrir(tituloLeitura2.getScene(), 2);
    }

    private void carregarLeituras() {
        mostrarCard(1, tituloLeitura1, textoLeitura1);
        mostrarCard(2, tituloLeitura2, textoLeitura2);
    }

    private void mostrarCard(int id, Label titulo, TextArea texto) {
        Leitura l = leituraDAO.buscarPorId(id);
        if (l == null) {
            titulo.setText("Sem leitura disponível");
            texto.setText("");
        } else {
            titulo.setText(l.getTitulo());
            texto.setText(l.getTexto());
        }
    }
    @FXML
    private void aoClicarVerVideo() {
        abrirNoNavegador("https://www.youtube.com/watch?v=8cb1i5Eg05U");
    }

    @FXML
    private void aoClicarVerVideo2() {
        abrirNoNavegador("https://www.youtube.com/watch?v=9OtAw4Fqlks");
    }

    private void abrirNoNavegador(String url) {
        try {
            java.awt.Desktop.getDesktop().browse(new java.net.URI(url));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /*public void setNivel(String nivel) {
        System.out.println("Nível recebido: [" + nivel + "]");
        estilos = new EstiloDAO().listarPorNivel(nivel);
        System.out.println("Estilos encontrados: " + estilos.size());
        paginaAtual = 0;
        mostrarPagina();
    }*/

    /*private void mostrarPagina() {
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
        Image img = SeletorImagem.carregar(e.getImagem());
        if (img == null) {
            if (e.getImagem() != null && !e.getImagem().isBlank()) {
                System.out.println("Imagem não encontrada para o estilo '" + e.getNome() + "': " + e.getImagem());
            }
            return null;
        }
        if (img.isError()) {
            System.out.println("Imagem inválida para o estilo '" + e.getNome() + "' (" + e.getImagem() + ")");
        }
        return img;
    }*/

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
