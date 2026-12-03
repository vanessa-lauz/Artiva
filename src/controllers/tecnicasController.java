
package controllers;

import dao.TecnicaDAO;
import model.Tecnica;
import util.SeletorImagem;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;

import java.util.ArrayList;
import java.util.List;
import java.io.IOException;

public class tecnicasController {

    @FXML private HBox linhaTecnicas1;
    @FXML private HBox linhaTecnicas2;

    @FXML private Button botaoAnterior;
    @FXML private Button botaoProximo;

    @FXML private Button addTecnica;
    @FXML private Button editTecnica;
    @FXML private Button excluirTecnica;
    private final TecnicaDAO tecnicaDAO = new TecnicaDAO();
    private List<Tecnica> tecnicas = new ArrayList<>();
    private Pane cardSelecionado;
    private Tecnica tecnicaSelecionada = null;
    @FXML
    private int paginaAtual = 0;

    private static final int TECNICAS_POR_PAGINA = 6;

    @FXML
    public void initialize() {
        carregarTecnicas();
        addTecnica.setOnAction(e -> aoAdicionar());
        editTecnica.setOnAction(e -> aoEditar());
        excluirTecnica.setOnAction(e -> aoExcluir());
    }

    private void carregarTecnicas() {

        tecnicas = tecnicaDAO.listarTodas();

        paginaAtual = 0;

        mostrarPagina();
    }

    // ADICIONAR TÉCNICA
    private void aoAdicionar() {
        abrirEdicaoCriacao(null);
    }

    private void abrirTecnica(Tecnica tecnica) {
        try {
            Scene cena = linhaTecnicas1.getScene();
            Parent telaAnterior = cena.getRoot();

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/telasFXML/telaTecnica.fxml")
            );

            Parent tela = loader.load();

            tecnicaController controller = loader.getController();

            controller.prepararTela(tecnica, () -> {
                cena.setRoot(telaAnterior);
                carregarTecnicas();
            });

            cena.setRoot(tela);

        } catch (IOException e) {
            e.printStackTrace();

            new Alert(
                    Alert.AlertType.ERROR,
                    "Não foi possível abrir os detalhes da técnica."
            ).showAndWait();
        }
    }


    // EDITAR TÉCNICA
    private void aoEditar() {
        if (tecnicaSelecionada == null) {
            new Alert(Alert.AlertType.WARNING,
                    "Selecione uma técnica para editar.").showAndWait();
            return;
        }

        abrirEdicaoCriacao(tecnicaSelecionada);
    }


    // ABRIR FORMULÁRIO PARA CRIAR OU EDITAR
    private void abrirEdicaoCriacao(Tecnica tecnica) {
        try {
            Scene cena = linhaTecnicas1.getScene();
            Parent telaAnterior = cena.getRoot();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/criar+editarTecnica.fxml"));
            Parent tela = loader.load();
            criarTecnica controller = loader.getController();
            Runnable aoConcluir = () -> {
                cena.setRoot(telaAnterior);
                tecnicaSelecionada = null;
                cardSelecionado = null;
                carregarTecnicas();
            };
            if (tecnica == null) {
                controller.prepararCriacao(aoConcluir);
            } else {
                controller.prepararEdicao(tecnica, aoConcluir);
            }

            cena.setRoot(tela);

        } catch (IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,
                    "Não foi possível abrir o formulário de técnica.").showAndWait();
        }
    }


    // EXCLUIR TÉCNICA
    private void aoExcluir() {
        if (tecnicaSelecionada == null) {
            new Alert(Alert.AlertType.WARNING,
                    "Selecione uma técnica para excluir.").showAndWait();
            return;
        }

        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Excluir técnica");
        confirmacao.setHeaderText("Deseja realmente excluir esta técnica?");
        confirmacao.setContentText(tecnicaSelecionada.getNome());

        confirmacao.showAndWait().ifPresent(resposta -> {
            if (resposta == ButtonType.OK) {

                boolean excluiu = tecnicaDAO.deletar(
                        tecnicaSelecionada.getIdTecnica()
                );

                if (excluiu) {
                    tecnicaSelecionada = null;
                    cardSelecionado = null;
                    carregarTecnicas();

                    new Alert(Alert.AlertType.INFORMATION,
                            "Técnica excluída com sucesso.").showAndWait();

                } else {
                    new Alert(Alert.AlertType.ERROR,
                            "Não foi possível excluir a técnica.").showAndWait();
                }
            }
        });
    }

    private void mostrarPagina() {

        linhaTecnicas1.getChildren().clear();
        linhaTecnicas2.getChildren().clear();

        int inicio = paginaAtual * TECNICAS_POR_PAGINA;

        int fim = Math.min(
                inicio + TECNICAS_POR_PAGINA,
                tecnicas.size()
        );

        for (int i = inicio; i < fim; i++) {

            Tecnica tecnica = tecnicas.get(i);

            Pane card = criarCard(tecnica);

            if (i - inicio < 3) {
                linhaTecnicas1.getChildren().add(card);
            } else {
                linhaTecnicas2.getChildren().add(card);
            }
        }

        botaoAnterior.setDisable(paginaAtual == 0);
        botaoProximo.setDisable(fim >= tecnicas.size());
    }

    private Pane criarCard(Tecnica tecnica) {
        Pane card = new Pane();
        card.setPrefSize(400, 213);
        card.setMinSize(400, 213);
        card.setMaxSize(400, 213);

        card.setCursor(Cursor.HAND);
        ImageView fundo = new ImageView(new Image(getClass().getResource("/resources/images/Rectangle 25.png").toExternalForm()));

        fundo.setFitWidth(400);
        fundo.setFitHeight(213);
        fundo.setPreserveRatio(false);

        ImageView imagem = new ImageView(SeletorImagem.carregar(tecnica.getImagem()));

        imagem.setFitWidth(147);
        imagem.setFitHeight(145);
        imagem.setPreserveRatio(true);
        imagem.setLayoutX(32);
        imagem.setLayoutY(34);

        Label nome = new Label(tecnica.getNome());
        nome.setLayoutX(190);
        nome.setLayoutY(34);
        nome.setPrefWidth(180);
        nome.setPrefHeight(145);
        nome.setWrapText(true);

        nome.setStyle(
                "-fx-font-size: 26px;" +
                        "-fx-alignment: center;" +
                        "-fx-text-fill: #02053a;"
        );

        card.getChildren().addAll(fundo, imagem, nome);
        card.setOnMouseClicked(event -> {
            if (event.getClickCount() == 1) {
                tecnicaSelecionada = tecnica;

                if (cardSelecionado != null) {
                    cardSelecionado.setStyle("");
                }
                cardSelecionado = card;
                card.setStyle(
                        "-fx-border-color: #CA5617;" +
                                "-fx-border-width: 3px;" +
                                "-fx-border-radius: 10px;"
                );

            } else if (event.getClickCount() == 2) {
                abrirTecnica(tecnica);
            }
        });
        return card;
    }


    private void voltarParaLista(Scene cena) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaTecnicas.fxml"));
            Parent raiz = loader.load();
            cena.setRoot(raiz);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void paginaAnterior() {
        if (paginaAtual > 0) {
            paginaAtual--;
            tecnicaSelecionada = null;
            cardSelecionado = null;
            mostrarPagina();
        }
    }

    @FXML
    private void proximaPagina() {
        if ((paginaAtual + 1) * TECNICAS_POR_PAGINA < tecnicas.size()) {
            paginaAtual++;
            tecnicaSelecionada = null;
            cardSelecionado = null;
            mostrarPagina();
        }
    }

    @FXML
    private void voltarTelaInicial() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaInicial.fxml"));
            Parent tela = loader.load();
            Scene cena = linhaTecnicas1.getScene();
            cena.setRoot(tela);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
