package controllers;

import dao.AutorDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.TilePane;
import javafx.stage.Stage;
import model.Autor;

import java.io.InputStream;
import java.util.List;

public class explorarController {
    private static final int COLUNAS = 4;                   // cartões por linha
    private static final int LINHAS = 2;                    // linhas por página
    private static final int POR_PAGINA = COLUNAS * LINHAS; // 6 cartões por página

    @FXML private TilePane areaCartoes;  // quebra linha sozinho: 3 por linha
    @FXML private Button botaoAnterior;
    @FXML private Button botaoProximo;

    private List<Autor> autores;   // TODOS os autores do banco
    private int paginaAtual = 0;   // 0 = primeira página
    private Image imgMoldura;      // carregada uma vez só e reaproveitada

    @FXML
    public void initialize() { // roda sozinho quando a tela abre
        imgMoldura = new Image(getClass().getResourceAsStream("/resources/images/moldura.png"));
        autores = new AutorDAO().listarAutores();
        System.out.println("Explorar: " + autores.size() + " autores vindos do banco"); // DIAGNÓSTICO
        mostrarPagina();
    }

    // desenha na tela só os cartões da página atual
    private void mostrarPagina() {
        areaCartoes.getChildren().clear();
        if (autores.isEmpty()) { // em vez de tela em branco, avisa que não veio nada
            areaCartoes.getChildren().add(new Label("Nenhum autor encontrado. Veja o console."));
        }
        int inicio = paginaAtual * POR_PAGINA;
        int fim = Math.min(inicio + POR_PAGINA, autores.size());

        for (int i = inicio; i < fim; i++) {
            areaCartoes.getChildren().add(criarCartao(autores.get(i)));
        }

        botaoAnterior.setDisable(paginaAtual == 0);       // sem página antes da primeira
        botaoProximo.setDisable(fim >= autores.size());   // sem página depois da última
    }

    // monta UM cartão: fundo creme + foto + moldura por cima + plaquinha com o nome
    private StackPane criarCartao(Autor autor) {
        ImageView foto = new ImageView();
        foto.setFitWidth(176);   // cabe na abertura da moldura (80 por cento da largura dela)
        foto.setFitHeight(226);  // e 84 por cento da altura
        foto.setPreserveRatio(true);
        if (autor.getImagem() != null) {
            InputStream arquivo = getClass().getResourceAsStream("/resources/images/" + autor.getImagem());
            if (arquivo != null) {
                foto.setImage(new Image(arquivo));
            } else {
                System.out.println("Imagem não encontrada: " + autor.getImagem());
            }
        }

        ImageView moldura = new ImageView(imgMoldura);
        moldura.setFitWidth(220);
        moldura.setPreserveRatio(true);

        StackPane quadro = new StackPane(foto, moldura); // o último fica por cima
        quadro.setStyle("-fx-background-color: #FFF8F0; -fx-background-radius: 18;"
                + "-fx-border-color: #E8D9C8; -fx-border-radius: 18; -fx-padding: 20;");

        Label nome = new Label(autor.getNome());
        nome.setStyle("-fx-background-color: #F3E3CC; -fx-border-color: #E0C9A6;"
                + "-fx-text-fill: #B8702E; -fx-font-family: 'Cormorant Garamond';"
                + "-fx-font-size: 26; -fx-font-weight: bold; -fx-padding: 2 10 2 10;"
                + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 5, 0, 0, 2);");
        nome.setTranslateY(14); // desce um pouco, para a plaquinha sair da borda do cartão

        StackPane cartao = new StackPane(quadro, nome);
        StackPane.setAlignment(nome, Pos.BOTTOM_CENTER);
        cartao.setCursor(Cursor.HAND);
        cartao.setOnMouseClicked(e -> abrirAutor(e, autor)); // clicar abre a tela do autor
        return cartao;
    }

    private void abrirAutor(MouseEvent event, Autor autor) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaAutor.fxml"));
            Scene scene = new Scene(loader.load());
            autorController controller = loader.getController();
            controller.setAutor(autor);
            controller.setOrigemRetorno("explorar");//VARIAVEL auxiliar pra troca de telas no metodo do autorcontroller
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void proximaPagina() {
        paginaAtual++;
        mostrarPagina();
    }

    @FXML
    private void paginaAnterior() {
        paginaAtual--;
        mostrarPagina();
    }

    @FXML
    private void voltarTelaInicial(ActionEvent event) {
        Node source=(Node)event.getSource();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaInicial.fxml"));
            Scene scene = new Scene(loader.load());
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}