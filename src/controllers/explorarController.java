package controllers;

import dao.AutorDAO;
import dao.ObraDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Side;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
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

    @FXML private Pane quadroAutor, quadroAutor2, quadroAutor3, quadroAutor4, quadroAutor5, quadroAutor6, caixa, caixa2, caixa3, caixa4, caixa5, caixa6;
    @FXML private Pane quadroObra, quadroObra2, quadroObra3, quadroObra4, quadroObra5, quadroObra6;
    @FXML private ImageView fotoAutor, fotoAutor2, fotoAutor3, fotoAutor4, fotoAutor5, fotoAutor6;
    @FXML private ImageView imgObra, imgObra2, imgObra3, imgObra4, imgObra5, imgObra6;
    @FXML private Label nomeAutor, nomeAutor2, nomeAutor3, nomeAutor4, nomeAutor5, nomeAutor6;
    @FXML private Label nomeObra, nomeObra2, nomeObra3, nomeObra4, nomeObra5, nomeObra6;
    @FXML private Button botaoAnterior, botaoProximo, addAutor, editAutor, excluirAutor, escolherTipo, addObra, editObra, excluirObra;

    private final AutorDAO autorDAO = new AutorDAO();
    private final ObraDAO obraDAO=new ObraDAO();
    private ContextMenu menuTipo;
    private List<Autor> autores;
    private int paginaAtual = 0;
    private Autor autorAtual;

    private Pane[] quadrosAutores;
    private Pane[] quadrosObras;
    private ImageView[] fotosAutores;
    private ImageView[] fotosObras;
    private Label[] nomesAutores;
    private Label[] nomesObras;
    private Pane[] caixas;

    @FXML
    public void initialize() {
        quadrosAutores = new Pane[]{quadroAutor, quadroAutor2, quadroAutor3, quadroAutor4, quadroAutor5, quadroAutor6};
        fotosAutores = new ImageView[]{fotoAutor, fotoAutor2, fotoAutor3, fotoAutor4, fotoAutor5, fotoAutor6};
        nomesAutores = new Label[]{nomeAutor, nomeAutor2, nomeAutor3, nomeAutor4, nomeAutor5, nomeAutor6};
        caixas = new Pane[]{caixa, caixa2, caixa3, caixa4, caixa5, caixa6};

        quadrosObras = new Pane[]{quadroObra, quadroObra2, quadroObra3, quadroObra4, quadroObra5, quadroObra6};
        fotosObras = new ImageView[]{imgObra, imgObra2, imgObra3, imgObra4, imgObra5, imgObra6};
        nomesObras = new Label[]{nomeObra, nomeObra2, nomeObra3, nomeObra4, nomeObra5, nomeObra6};

        for (int i = 0; i < POR_PAGINA; i++) {
            if (quadrosAutores[i] == null) {
                System.out.println("ERRO: quadrosAutores[" + i + "] está null");
            }
            if (caixas[i] == null) {
                System.out.println("ERRO: caixas[" + i + "] está null");
            }
            final int posicao = i;
            quadrosAutores[i].setCursor(Cursor.HAND);
            caixas[i].setCursor(Cursor.HAND);
            quadrosAutores[i].setOnMouseClicked(e -> aoClicarAutor(e, posicao));
            caixas[i].setOnMouseClicked(e -> aoClicarAutor(e, posicao));

        }
        menuTipo = new ContextMenu();
        MenuItem itemObras = new MenuItem("Obras");
        MenuItem itemEstilo = new MenuItem("Estilo");
        MenuItem itemAutores = new MenuItem("Autores");
        MenuItem itemTecnicas = new MenuItem("Técnicas");
        MenuItem itemMateriais = new MenuItem("Materiais");

        itemObras.setOnAction(e -> selecionarTipoExplorar("OBRAS"));
        itemEstilo.setOnAction(e -> selecionarTipoExplorar("ESTILO"));
        itemAutores.setOnAction(e -> selecionarTipoExplorar("AUTORES"));
        itemTecnicas.setOnAction(e -> selecionarTipoExplorar("TECNICAS"));
        itemMateriais.setOnAction(e -> selecionarTipoExplorar("MATERIAIS"));

        menuTipo.getItems().addAll(itemObras, itemEstilo, itemAutores, itemTecnicas, itemMateriais);
        if (escolherTipo != null) {
            escolherTipo.setOnAction(e -> menuTipo.show(escolherTipo, Side.BOTTOM, 0, 4));
        }
        if (addAutor != null) addAutor.setOnAction(e -> abrirEdicaoCriacao(null, addAutor));
        if (addObra != null) {
            addObra.setOnAction(e -> abrirCriacaoObra(addObra));
        }
        if (editAutor != null) editAutor.setOnAction(e -> editarAutorAtual());
        if (excluirAutor != null) excluirAutor.setOnAction(e -> deletarAutorAtual());
        recarregarAutores();
    }

    public void setAutor(Autor autor) {
        this.autorAtual = autor;
    }

    private void mostrarPagina() {
        int inicio = paginaAtual * POR_PAGINA;

        for (int i = 0; i < POR_PAGINA; i++) {
            if (quadrosAutores[i] != null) {
                quadrosAutores[i].setVisible(false);
            }
            int indice = inicio + i;
            if (indice < autores.size()) {
                Autor a = autores.get(indice);
                nomesAutores[i].setText(a.getNome());
                fotosAutores[i].setImage(carregarImagem(a));
                quadrosAutores[i].setVisible(true);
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
                quadrosAutores[i].setVisible(false);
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
        if (origem.getScene() == null || origem.getScene().getWindow() == null) return;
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

    private void abrirCriacaoObra(Node origem) {
        Scene cena = origem.getScene();
        Runnable voltar = () ->
                trocaTela.<Object>trocarTela(
                        cena,
                        "/telasFXML/telaObras.fxml",
                        null
                );

        trocaTela.<criarObra>trocarTela(
                cena,
                "/telasFXML/criar+editarObra.fxml",
                ctrl -> ctrl.prepararCriacao(voltar)
        );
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

    private void aoClicarAutor(MouseEvent e, int posicao) {
        e.consume();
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

    private void selecionarTipoExplorar(String tipo) {
        Scene cena = escolherTipo.getScene();
        switch (tipo) {
            case "OBRAS" -> {
                trocaTela.<Object>trocarTela(
                        cena,
                        "/telasFXML/telaObras.fxml",
                        null
                );
            }
            case "ESTILO" -> {
                trocaTela.<Object>trocarTela(cena,
                        "/telasFXML/telaEstilos.fxml",
                        null
                );
            }
            case "AUTORES" -> {
                paginaAtual = 0;
                autorAtual = null;
                recarregarAutores();
            }
            case "TECNICAS" -> trocaTela.<Object>trocarTela(cena, "/telasFXML/telaTecnicas.fxml", null);
            case "MATERIAIS" -> trocaTela.<Object>trocarTela(cena, "/telasFXML/telaMateriais.fxml", null);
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