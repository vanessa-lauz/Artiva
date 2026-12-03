package controllers;

import dao.AutorDAO;
import javafx.event.ActionEvent;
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
import model.Autor;
import util.SeletorImagem;
import util.trocaTela;

import java.util.List;
import java.util.Optional;

public class explorarController {
    private static final int POR_PAGINA = 6; // 3 colunas e 2 linhas

    @FXML private Pane quadroAutor, quadroAutor2, quadroAutor3, quadroAutor4, quadroAutor5, quadroAutor6,caixa, caixa2, caixa3, caixa4, caixa5, caixa6;
    @FXML private ImageView fotoAutor, fotoAutor2, fotoAutor3, fotoAutor4, fotoAutor5, fotoAutor6;
    @FXML private Label nomeAutor, nomeAutor2, nomeAutor3, nomeAutor4, nomeAutor5, nomeAutor6;
    @FXML private Button botaoAnterior, botaoProximo, addAutor, editAutor, excluirAutor;

    private final AutorDAO autorDAO = new AutorDAO();
    private List<Autor> autores;
    private int paginaAtual = 0;
    private Autor autorAtual;

    private Pane[] quadros;
    private ImageView[] fotos;
    private Label[] nomes;
    private Pane[] caixas;

    public void setAutor(Autor autor) {
        this.autorAtual = autor;
    }

    private void mostrarPagina() {
        int inicio = paginaAtual * POR_PAGINA;

        for (int i = 0; i < POR_PAGINA; i++) {
            int indice = inicio + i;
            if (indice < autores.size()) {
                Autor a = autores.get(indice);
                nomes[i].setText(a.getNome());
                fotos[i].setImage(carregarImagem(a));
                quadros[i].setVisible(true);
                caixas[i].setVisible(true);

                boolean selecionado = autorAtual != null && autorAtual.getIdAutor() == a.getIdAutor();
                caixas[i].setStyle(
                        "-fx-background-color: " + (selecionado ? "#E8D2B5;" : "#F4E6D2;")
                                + "-fx-background-radius: 4;"
                                + "-fx-border-color: " + (selecionado ? "#8C5A2B;" : "#E2CCA9;")
                                + "-fx-border-width: " + (selecionado ? "2;" : "1;")
                                + "-fx-border-radius: 4;"
                                + "-fx-min-width: 160;"
                                + "-fx-min-height: 36;"
                                + "-fx-padding: 4 14 4 14;"
                                + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.18), 6, 0, 0, 2);"
                );
            } else {
                quadros[i].setVisible(false);
                caixas[i].setVisible(false);
            }
        }

        botaoAnterior.setDisable(paginaAtual == 0);
        botaoProximo.setDisable(inicio + POR_PAGINA >= autores.size());
    }

    private Image carregarImagem(Autor a) {
        Image img = SeletorImagem.carregar(a.getImagem());
        if (img == null && a.getImagem() != null && !a.getImagem().isBlank()) {
            System.out.println("Imagem não encontrada para o autor '" + a.getNome() + "': " + a.getImagem());
        }
        return img;
    }

    private void abrirAutor(MouseEvent event, Autor autor) {
        this.autorAtual = autor;
        Node origem = (Node) event.getSource();
        if (origem.getScene() == null || origem.getScene().getWindow() == null) return;  // tela já foi trocada
        Stage stage = (Stage) origem.getScene().getWindow();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaAutor.fxml"));
            Scene scene = new Scene(loader.load());
            autorController controller = loader.getController();
            controller.setAutor(autor);
            controller.setOrigemRetorno("explorar");
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void proximaPagina() {
        if ((paginaAtual + 1) * POR_PAGINA < autores.size()) {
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

    private void abrirEdicaoCriacao(Autor autor, Node origem) {
        Scene cena = origem.getScene();
        Runnable voltar = () -> trocaTela.<Object>trocarTela(cena, "/telasFXML/telaExplorar.fxml", null);
        trocaTela.<criarAutor>trocarTela(cena, "/telasFXML/criar+editarAutor.fxml", ctrl -> {
            if (autor == null) {
                ctrl.prepararCriacao(voltar);
            } else {
                ctrl.prepararEdicao(autor, voltar);
            }
        });
    }

    private void avisarSelecao() {
        new Alert(Alert.AlertType.INFORMATION, "Clique em um autor para selecioná-lo primeiro.").show();
    }

    private void editarAutorAtual() {
        if (autorAtual == null) { avisarSelecao(); return; }
        Autor completo = autorDAO.buscarPorId(autorAtual.getIdAutor());
        abrirEdicaoCriacao(completo != null ? completo : autorAtual, editAutor);
    }

    private void deletarAutorAtual() {
        if (autorAtual == null) { avisarSelecao(); return; }

        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Confirmar exclusão");
        confirmacao.setHeaderText("Excluir autor");
        confirmacao.setContentText("Deseja realmente excluir \"" + autorAtual.getNome() + "\"?");

        Optional<ButtonType> resultado = confirmacao.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            if (autorDAO.deletar(autorAtual.getIdAutor())) {
                autorAtual = null;
                recarregarAutores();
            } else {
                new Alert(Alert.AlertType.ERROR, "Não foi possível excluir o autor.").show();
            }
        }
    }

    private void recarregarAutores() {
        autores = autorDAO.listarAutores();
        int maxPagina = Math.max(0, (autores.size() - 1) / POR_PAGINA);
        if (paginaAtual > maxPagina) {
            paginaAtual = maxPagina;
        }
        mostrarPagina();
    }

    @FXML
    public void initialize() {
            quadros = new Pane[]{quadroAutor, quadroAutor2, quadroAutor3, quadroAutor4, quadroAutor5, quadroAutor6};
        fotos = new ImageView[]{fotoAutor, fotoAutor2, fotoAutor3, fotoAutor4, fotoAutor5, fotoAutor6};
        nomes = new Label[]{nomeAutor, nomeAutor2, nomeAutor3, nomeAutor4, nomeAutor5, nomeAutor6};
        caixas = new Pane[]{caixa, caixa2, caixa3, caixa4, caixa5, caixa6};

        for (int i = 0; i < POR_PAGINA; i++) {
            final int posicao = i;
            quadros[i].setCursor(Cursor.HAND);
            caixas[i].setCursor(Cursor.HAND);
            quadros[i].setOnMouseClicked(e -> aoClicarAutor(e, posicao));
            caixas[i].setOnMouseClicked(e -> aoClicarAutor(e, posicao));
        }

        if (addAutor != null) addAutor.setOnAction(e -> abrirEdicaoCriacao(null, addAutor));
        if (editAutor != null) editAutor.setOnAction(e -> editarAutorAtual());
        if (excluirAutor != null) excluirAutor.setOnAction(e -> deletarAutorAtual());

        System.out.println("addAutor: " + addAutor + " | editAutor: " + editAutor + " | excluirAutor: " + excluirAutor);

        recarregarAutores();
        System.out.println("Explorar: " + autores.size() + " autores vindos do banco");
        System.out.println("criarAutor: initialize terminou, botões ligados");
    }

    private void aoClicarAutor(MouseEvent e, int posicao) {
        e.consume();                                   // impede o clique de passar para o segundo handler
        int indice = paginaAtual * POR_PAGINA + posicao;
        if (indice >= autores.size() || e.getButton() != MouseButton.PRIMARY) return;

        Autor clicado = autores.get(indice);
        if (e.getClickCount() == 2) {
            abrirAutor(e, clicado);
        } else {
            autorAtual = clicado;
            mostrarPagina();
        }
    }

    @FXML
    private void voltarTelaInicial(ActionEvent event) {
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