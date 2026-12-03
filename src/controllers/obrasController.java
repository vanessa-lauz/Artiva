package controllers;

import dao.ObraDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import model.Obra;
import util.SeletorImagem;
import util.trocaTela;

import java.util.List;
import java.util.Optional;

public class obrasController {

    private static final int POR_PAGINA = 6;
    @FXML private Pane quadroObra, quadroObra2, quadroObra3,quadroObra4, quadroObra5, quadroObra6;
    @FXML private Pane caixa, caixa2, caixa3, caixa4, caixa5, caixa6;
    @FXML private ImageView imgObra, imgObra2, imgObra3,imgObra4, imgObra5, imgObra6;
    @FXML private Label nomeObra, nomeObra2, nomeObra3,nomeObra4, nomeObra5, nomeObra6;
    @FXML private Button botaoAnterior, botaoProximo, addObra, editObra, excluirObra;

    private final ObraDAO obraDAO = new ObraDAO();
    private Obra obraSelecionada;
    private int indiceSelecionado = -1;
    private String[] estilosOriginais;
    private List<Obra> obras;
    private int paginaAtual = 0;
    private Obra obraAtual;
    private Pane[] quadros;
    private Pane[] caixas;
    private ImageView[] imagens;
    private Label[] nomes;

    @FXML
    public void initialize() {
        quadros = new Pane[]{quadroObra, quadroObra2, quadroObra3,quadroObra4, quadroObra5, quadroObra6};
        caixas = new Pane[]{caixa, caixa2, caixa3,caixa4, caixa5, caixa6};
        imagens = new ImageView[]{imgObra, imgObra2, imgObra3,imgObra4, imgObra5, imgObra6};
        nomes = new Label[]{nomeObra, nomeObra2, nomeObra3,nomeObra4, nomeObra5, nomeObra6};
        estilosOriginais = new String[POR_PAGINA];
        if (addObra != null) {
            addObra.setOnAction(e -> abrirCriacaoObra(addObra));
        }
        for (int i = 0; i < POR_PAGINA; i++) {
            final int posicao = i;
            estilosOriginais[i] = caixas[i].getStyle();
            quadros[i].setCursor(Cursor.HAND);
            caixas[i].setCursor(Cursor.HAND);
            quadros[i].setOnMouseClicked(
                    e -> aoClicarObra(e, posicao)
            );
        }
        editObra.setDisable(true);
        editObra.setOnAction(e -> abrirEdicaoObra(editObra));
        excluirObra.setDisable(true);
        excluirObra.setOnAction(e -> deletarObraSelecionada());
        recarregarObras();
    }

    private void recarregarObras() {
        List<Obra> resultado = obraDAO.listarTodas();
        //System.out.println("Tamanho retornado pelo DAO: " + resultado.size());
        obras = resultado;
        //System.out.println("Tamanho atribuído a obras: " + obras.size());
        /*System.out.println("Total de obras: " + obras.size());
        for (int i = 0; i < obras.size(); i++) {
            System.out.println(i + " - " + obras.get(i).getNome());
        }*/
        paginaAtual = 0;
        mostrarPagina();
    }

    private void abrirCriacaoObra(Node origem) {
        Scene cena = origem.getScene();
        Runnable voltar = () ->
                trocaTela.<Object>trocarTela(cena,"/telasFXML/telaObras.fxml",null);

        trocaTela.<criarObra>trocarTela(cena,"/telasFXML/criar+editarObras.fxml",ctrl -> ctrl.prepararCriacao(voltar));
    }

    private void abrirEdicaoObra(Node origem) {
        if (obraSelecionada == null) {
            return;
        }
        Scene cena = origem.getScene();
        Obra obra = obraSelecionada;
        Runnable voltar = () ->
                trocaTela.<Object>trocarTela(cena,"/telasFXML/telaObras.fxml",null);
        trocaTela.<criarObra>trocarTela(cena,"/telasFXML/criar+editarObras.fxml",ctrl -> ctrl.prepararEdicao(obra, voltar));
    }

    private void deletarObraSelecionada() {
        if (obraSelecionada == null) {
            avisarSelecao();
            return;
        }

        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Confirmar exclusão");
        confirmacao.setHeaderText("Excluir obra");
        confirmacao.setContentText(
                "Deseja realmente excluir \"" + obraSelecionada.getNome() + "\"?"
        );

        Optional<ButtonType> resultado = confirmacao.showAndWait();

        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {

            if (obraDAO.deletar(obraSelecionada.getIdObra())) {

                obraSelecionada = null;
                indiceSelecionado = -1;

                editObra.setDisable(true);
                excluirObra.setDisable(true);

                recarregarObras();

            } else {
                new Alert(
                        Alert.AlertType.ERROR,
                        "Não foi possível excluir a obra."
                ).show();
            }
        }
    }

    private void mostrarPagina() {
        int inicio = paginaAtual * POR_PAGINA;
        for (int i = 0; i < POR_PAGINA; i++) {
            int indice = inicio + i;

            if (indice < obras.size()) {
                Obra obra = obras.get(indice);
                nomes[i].setText(obra.getNome());
                Image imagem = SeletorImagem.carregar(obra.getImagem());
                imagens[i].setImage(imagem);
                quadros[i].setVisible(true);
                quadros[i].setManaged(true);
                caixas[i].setStyle(estilosOriginais[i]);
                //System.out.println("Imagem: " + obra.getNome());
                //CHECAR TAMANHOS
                /*if (imagem != null) {
                    System.out.println("Largura: " + imagem.getWidth());
                    System.out.println("Altura: " + imagem.getHeight());
                } else {
                    System.out.println("Imagem não encontrada para: " + obra.getNome());
                }*/
                if (indice == indiceSelecionado) {
                    caixas[i].setStyle(
                            "-fx-background-color: #F1E2C9;" +
                                    "-fx-border-color: #9A6238;" +
                                    "-fx-border-width: 3;" +
                                    "-fx-border-radius: 5;" +
                                    "-fx-background-radius: 5;"
                    );
                }
            } else {
                quadros[i].setVisible(false);
                quadros[i].setManaged(false);
            }
        }

        botaoAnterior.setDisable(paginaAtual == 0);

        botaoProximo.setDisable(
                inicio + POR_PAGINA >= obras.size()
        );
    }

    private void aoClicarObra(MouseEvent event, int posicao) {
        event.consume();
        if (event.getButton() != MouseButton.PRIMARY) {
            return;
        }
        int indice = paginaAtual * POR_PAGINA + posicao;
        if (indice >= obras.size()) {
            return;
        }
        Obra clicada = obras.get(indice);
        if (event.getClickCount() == 2) {
            abrirObra(event, clicada);
        } else {
            obraSelecionada = clicada;
            indiceSelecionado = indice;
            editObra.setDisable(false);
            excluirObra.setDisable(false);
            mostrarPagina();
        }
    }

    private void abrirObra(MouseEvent event, Obra obra) {
        Node origem = (Node) event.getSource();
        Stage stage = (Stage) origem.getScene().getWindow();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaObra.fxml"));
            Scene scene = new Scene(loader.load());
            obraController controller = loader.getController();
            controller.setObra(obra);
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void avisarSelecao() {
        new Alert(Alert.AlertType.INFORMATION,"Clique em uma obra para selecioná-la primeiro.").show();
    }

    @FXML
    private void proximaPagina() {
        if ((paginaAtual + 1) * POR_PAGINA < obras.size()) {
            paginaAtual++;
            mostrarPagina();
        }
    }

    @FXML
    private void paginaAnterior() {
        if (paginaAtual > 0) {
            paginaAtual--;
            mostrarPagina();
        }
    }

    @FXML
    private void voltarTelaInicial(javafx.event.ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource())
                .getScene().getWindow();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaInicial.fxml"));
            Scene scene = new Scene(loader.load());
            stage.setScene(scene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
