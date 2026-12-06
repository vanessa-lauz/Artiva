package controllers;

import dao.EstiloDAO;
import dao.ObraDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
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
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import model.Estilo;
import model.Material;
import model.Obra;
import util.SeletorImagem;
import util.trocaTela;
import model.tipoMaterial;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class estiloController {
    private static final int COLUNAS = 3;
    private static final int LINHAS = 2;
    private static final int POR_PAGINA = COLUNAS * LINHAS;
    private static final double MOLDURA_DETALHE = 440;
    private static final String TELA_LISTA = "/telasFXML/telaEstilos.fxml";
    private static final String TELA_FORM = "/telasFXML/criar+editarEstilo.fxml";
    private boolean molduraColocada = false;

    @FXML private VBox obraFrame;
    @FXML private Text txtNome;
    @FXML private ImageView imgEstilo;
    @FXML private Text txtDescricao;
    @FXML private HBox caixaObras;
    @FXML private FlowPane areaCartoes;
    @FXML private Button botaoAnterior, botaoProximo;
    @FXML private Label labelNivel, labelPeriodo;

    // Botões: o código liga todos que existirem no FXML (os que não existirem ficam null e são ignorados)
    @FXML private Button addEstilo;                     // lista: novo estilo
    @FXML private Button editEstilo, excluirEstilo;     // ids no estilo do explorar
    private List<Estilo> listaEstilos = new ArrayList<>();
    private int paginaAtual = 0;
    private Image imgMoldura;
    private String nivelUsuario = "INICIANTE";          // nível temporário para testes
    private Estilo estiloAtual;                         // selecionado na lista, ou aberto no detalhe
    @FXML private Button escolherTipo;       // botão grid de tipo: opcional na tela de estilos

    // ---------- tela de DETALHE ----------

    public void setEstilo(Estilo estilo) {
        // busca de novo no banco, para mostrar sempre os dados e a imagem atuais
        Estilo fresco = new EstiloDAO().buscarPorId(estilo.getIdEstilo());
        this.estiloAtual = (fresco != null) ? fresco : estilo;

        txtNome.setText(estiloAtual.getNome());
        if (labelPeriodo != null) {
            labelPeriodo.setText(estiloAtual.getPeriodo() == null ? "" : estiloAtual.getPeriodo());
        }
        preencherImagem(estiloAtual);
        preencherObras(estiloAtual);
        colocarMoldura();
        txtDescricao.setText(estiloAtual.getDescricao() == null ? "" : estiloAtual.getDescricao());
    }

    private void preencherImagem(Estilo estilo) {
        Image img = SeletorImagem.carregar(estilo.getImagem());
        if (img == null && estilo.getImagem() != null && !estilo.getImagem().isBlank()) {
            System.out.println("Imagem não encontrada para o estilo: " + estilo.getNome());
        }
        imgEstilo.setImage(img);                        // null = sem imagem, mas a tela não quebra
    }

    // ---------- inicialização ----------

    @FXML
    public void initialize() {
        System.out.println("TELA ESTILOS CARREGADA!");
        try {
            imgMoldura = new Image(getClass().getResourceAsStream("/resources/images/moldura.png"));
            if (areaCartoes != null) {                  // só a tela de LISTA tem areaCartoes
                criarEstilos();
                filtrarEExibirPagina();
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (labelNivel != null) labelNivel.setText("Erro ao carregar os estilos.");
        }

        // fora do try: os botões funcionam mesmo se a lista falhar
        ligar(addEstilo, origem -> abrirEdicaoCriacao(null, origem));
        ligar(editEstilo, this::editarEstiloAtual);
        ligar(excluirEstilo, this::deletarEstiloAtual);

        System.out.println("Estilos -> addEstilo=" + addEstilo + " | editEstilo=" + editEstilo
                + " | excluirEstilo=" + excluirEstilo);
        // MenuTipoExplorar.ligar(escolherTipo, Navegacao.TELA_ESTILOS);
        // AVISO: para ativar, descomente a linha acima e coloque no telaEstilos.fxml um botão com
        // fx:id="escolherTipo" (e importe util.MenuTipoExplorar e util.Navegacao).
    }

    private void ligar(Button botao, Consumer<Node> acao) {
        if (botao != null) botao.setOnAction(e -> acao.accept(botao));
    }

    private void criarEstilos() {
        EstiloDAO dao = new EstiloDAO();
        listaEstilos.clear();
        listaEstilos.addAll(dao.listarEstilos());

        for (Estilo estilo : listaEstilos) {
            switch (estilo.getNome()) {
                case "Pop Art":
                    estilo.adicionarMaterial(novoMaterial("Tinta guache", "Tinta para pintura.", tipoMaterial.TINTA, null));
                    estilo.adicionarMaterial(novoMaterial("Papel Canson", "Papel para desenho.", tipoMaterial.SUPORTE, null));
                    break;
                case "Cubismo":
                    estilo.adicionarMaterial(novoMaterial("Lápis grafite", "Material para esboços.", null, null));
                    estilo.adicionarMaterial(novoMaterial("Régua", "Auxilia na construção das formas.", null, null));
                    break;
                case "Arte Naïf":
                    estilo.adicionarMaterial(novoMaterial("Tintas acrílicas", "Tintas para pintura.", tipoMaterial.TINTA, "tintaAcrilica.jpg"));
                    estilo.adicionarMaterial(novoMaterial("Pincéis", "Instrumentos para pintura.", tipoMaterial.PINCEL, "pinceis.jpg"));
                    break;
                case "Arte Metafísica":
                    estilo.adicionarMaterial(novoMaterial("Tela", "Superfície para pintura.", tipoMaterial.SUPORTE, "tela30x40.jpg"));
                    estilo.adicionarMaterial(novoMaterial("Tinta a óleo", "Material para pintura.", tipoMaterial.TINTA, "tintaOleo.jpg"));
                    break;
                case "Expressionismo":
                    estilo.adicionarMaterial(novoMaterial("Tinta guache", "Material para pintura.", tipoMaterial.TINTA, null));
                    break;
                case "Impressionismo":
                    estilo.adicionarMaterial(novoMaterial("Tintas a óleo", "Tintas para pintura.", tipoMaterial.TINTA, "tintaOleo.jpg"));
                    break;
                case "Surrealismo":
                    estilo.adicionarMaterial(novoMaterial("Lápis de cor", "Material para ilustração.", null, null));
                    break;
                case "Romantismo":
                    estilo.adicionarMaterial(novoMaterial("Tela", "Superfície para pintura.", tipoMaterial.SUPORTE, "tela30x40.jpg"));
                    break;
            }
        }
    }

    private Material novoMaterial(String nome, String descricao, tipoMaterial tipo, String imagem) {
        return new Material(0, nome, descricao, tipo, imagem);
    }

    private List<Estilo> obterEstilosFiltrados() {
        List<Estilo> filtrados = new ArrayList<>();
        String nivelSelecionado = nivelUsuario.trim().toUpperCase();
        if (labelNivel != null) {
            labelNivel.setText("Seu nível: " + nivelSelecionado);
        }
        for (Estilo estilo : listaEstilos) {
            String nivelDoEstilo = estilo.getNivelDificuldade();
            boolean semNivel = nivelDoEstilo == null || nivelDoEstilo.isBlank();
            if (semNivel || nivelDoEstilo.trim().toUpperCase().equals(nivelSelecionado)) {
                filtrados.add(estilo);
            }
        }
        return filtrados;
    }

    // ---------- moldura do detalhe ----------

    private void colocarMoldura() {
        if (molduraColocada || !(imgEstilo.getParent() instanceof Pane)
                || imgEstilo.getParent() instanceof StackPane) {
            return;
        }
        Pane pai = (Pane) imgEstilo.getParent();
        int posicao = pai.getChildren().indexOf(imgEstilo);

        double larguraAbertura = MOLDURA_DETALHE * 0.803;
        double alturaAbertura = MOLDURA_DETALHE * 1219.0 / 989 * 0.84;
        double sobra = 1.04;
        imgEstilo.setFitWidth(larguraAbertura * sobra);
        imgEstilo.setFitHeight(alturaAbertura * sobra);
        imgEstilo.setPreserveRatio(false);

        ImageView moldura = new ImageView(imgMoldura);
        moldura.setFitWidth(MOLDURA_DETALHE);
        moldura.setPreserveRatio(true);

        StackPane quadro = new StackPane();
        quadro.setLayoutX(imgEstilo.getLayoutX());
        quadro.setLayoutY(imgEstilo.getLayoutY());

        pai.getChildren().remove(imgEstilo);
        quadro.getChildren().addAll(imgEstilo, moldura);
        pai.getChildren().add(posicao, quadro);
        molduraColocada = true;
    }

    // ---------- tela de LISTA ----------

    private void filtrarEExibirPagina() {
        areaCartoes.getChildren().clear();
        List<Estilo> estilosFiltrados = obterEstilosFiltrados();
        if (estilosFiltrados.isEmpty()) {
            areaCartoes.getChildren().add(new Label("Nenhum estilo encontrado para este nível."));
            if (botaoAnterior != null) botaoAnterior.setDisable(true);
            if (botaoProximo != null) botaoProximo.setDisable(true);
            return;
        }
        int maxPagina = Math.max(0, (estilosFiltrados.size() - 1) / POR_PAGINA);
        if (paginaAtual > maxPagina) paginaAtual = maxPagina;       // útil depois de excluir

        int inicio = paginaAtual * POR_PAGINA;
        int fim = Math.min(inicio + POR_PAGINA, estilosFiltrados.size());
        for (int i = inicio; i < fim; i++) {
            areaCartoes.getChildren().add(criarCartao(estilosFiltrados.get(i)));
        }
        if (botaoAnterior != null) botaoAnterior.setDisable(paginaAtual == 0);
        if (botaoProximo != null) botaoProximo.setDisable(fim >= estilosFiltrados.size());
    }

    private String estiloDoQuadro(boolean selecionado) {
        return "-fx-background-color: " + (selecionado ? "#E8D2B5;" : "#FFF8F0;")
                + "-fx-background-radius: 18;"
                + "-fx-border-color: " + (selecionado ? "#8C5A2B;" : "#E8D9C8;")
                + "-fx-border-width: " + (selecionado ? "3;" : "1;")
                + "-fx-border-radius: 18; -fx-padding: 20;";
    }

    // Cartão grande com a moldura e a plaquinha com o nome do estilo
    private StackPane criarCartao(Estilo estilo) {
        ImageView preview = new ImageView();
        preview.setFitWidth(240);
        preview.setFitHeight(300);
        preview.setPreserveRatio(true);
        preview.setImage(SeletorImagem.carregar(estilo.getImagem()));

        ImageView moldura = new ImageView(imgMoldura);
        moldura.setFitWidth(290);
        moldura.setPreserveRatio(true);

        StackPane quadro = new StackPane(preview, moldura);
        boolean selecionado = estiloAtual != null && estiloAtual.getIdEstilo() == estilo.getIdEstilo();
        quadro.setStyle(estiloDoQuadro(selecionado));

        Label nome = new Label(estilo.getNome());
        nome.setStyle("-fx-background-color: #F3E3CC; -fx-border-color: #E0C9A6;"
                + "-fx-text-fill: #B8702E; -fx-font-family: 'Cormorant Garamond';"
                + "-fx-font-size: 24; -fx-font-weight: bold; -fx-padding: 2 10 2 10;"
                + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 5, 0, 0, 2);");
        nome.setTranslateY(16);

        StackPane cartao = new StackPane(quadro, nome);
        StackPane.setAlignment(nome, Pos.BOTTOM_CENTER);
        cartao.setCursor(Cursor.HAND);
        cartao.setUserData(estilo);
        cartao.setOnMouseClicked(e -> aoClicarEstilo(e, estilo));
        return cartao;
    }

    // um clique seleciona, dois cliques abrem (igual ao explorar de autores)
    private void aoClicarEstilo(MouseEvent e, Estilo estilo) {
        e.consume();
        if (e.getButton() != MouseButton.PRIMARY) return;
        if (e.getClickCount() == 2) {
            abrirEstilo(e, estilo);
            return;
        }
        estiloAtual = estilo;
        for (Node n : areaCartoes.getChildren()) {
            if (n instanceof StackPane cartao && cartao.getUserData() instanceof Estilo est) {
                StackPane quadro = (StackPane) cartao.getChildren().get(0);
                quadro.setStyle(estiloDoQuadro(est.getIdEstilo() == estilo.getIdEstilo()));
            }
        }
    }

    private void abrirEstilo(MouseEvent event, Estilo estilo) {
        Node origem = (Node) event.getSource();
        if (origem.getScene() == null || origem.getScene().getWindow() == null) return;
        Stage stage = (Stage) origem.getScene().getWindow();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaEstilo.fxml"));
            Scene scene = new Scene(loader.load());
            estiloController controller = loader.getController();
            controller.setEstilo(estilo);
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------- obras do estilo (detalhe) ----------

    private void preencherObras(Estilo estilo) {
        caixaObras.getChildren().clear();
        caixaObras.setSpacing(100);
        caixaObras.setAlignment(Pos.TOP_CENTER);
        List<Obra> obras = new ObraDAO().listarPorEstilo(estilo.getIdEstilo());
        if (obras.isEmpty()) {
            caixaObras.getChildren().add(new Label("Nenhuma obra cadastrada para este estilo."));
            return;
        }
        for (Obra obra : obras) {
            caixaObras.getChildren().add(criarCartaoObra(obra));
        }
    }

    private VBox criarCartaoObra(Obra obra) {
        ImageView img = new ImageView();
        img.setFitWidth(160);
        img.setFitHeight(200);
        img.setPreserveRatio(true);
        img.setImage(SeletorImagem.carregar(obra.getImagem()));

        StackPane areaImagem = new StackPane(img);
        areaImagem.setMinSize(160, 200);
        areaImagem.setPrefSize(160, 200);
        areaImagem.setMaxSize(160, 200);

        Label nomeObra = new Label(obra.getNome());
        nomeObra.setWrapText(true);
        nomeObra.setPrefWidth(160);
        nomeObra.setMaxWidth(160);
        nomeObra.setMinHeight(Region.USE_PREF_SIZE);
        nomeObra.setTextAlignment(TextAlignment.CENTER);
        nomeObra.getStyleClass().add("nomeVbox");

        VBox card = new VBox(8, areaImagem, nomeObra);
        card.setAlignment(Pos.TOP_CENTER);
        return card;
    }

    @FXML
    private void proximaPagina() {
        paginaAtual++;
        filtrarEExibirPagina();
    }

    @FXML
    private void paginaAnterior() {
        if (paginaAtual > 0) paginaAtual--;
        filtrarEExibirPagina();
    }

    // ---------- CRUD: abrir formulário, editar e deletar ----------

    private void avisarSelecao() {
        new Alert(Alert.AlertType.INFORMATION, "Clique em um estilo para selecioná-lo primeiro.").show();
    }

    // estilo == null: criar. origem: o botão clicado (para achar a Scene)
    private void abrirEdicaoCriacao(Estilo estilo, Node origem) {
        Scene cena = origem.getScene();
        Runnable voltar = () -> trocaTela.<Object>trocarTela(cena, TELA_LISTA, null);
        trocaTela.<criarEstilo>trocarTela(cena, TELA_FORM, ctrl -> {
            if (estilo == null) ctrl.prepararCriacao(voltar);
            else ctrl.prepararEdicao(estilo, voltar);
        });
    }

    private void editarEstiloAtual(Node origem) {
        if (estiloAtual == null) { avisarSelecao(); return; }
        Estilo completo = new EstiloDAO().buscarPorId(estiloAtual.getIdEstilo());
        abrirEdicaoCriacao(completo != null ? completo : estiloAtual, origem);
    }

    private void deletarEstiloAtual(Node origem) {
        if (estiloAtual == null) { avisarSelecao(); return; }
        Scene cena = origem.getScene();
        Alert conf = new Alert(Alert.AlertType.CONFIRMATION,
                "Deletar o estilo \"" + estiloAtual.getNome() + "\"?", ButtonType.YES, ButtonType.NO);
        conf.showAndWait().filter(b -> b == ButtonType.YES).ifPresent(b -> {
            if (new EstiloDAO().deletar(estiloAtual.getIdEstilo())) {
                estiloAtual = null;
                if (areaCartoes != null) {              // na lista: só refaz os cartões
                    criarEstilos();
                    filtrarEExibirPagina();
                } else {                                // no detalhe: volta para a lista
                    trocaTela.<Object>trocarTela(cena, TELA_LISTA, null);
                }
            } else {
                new Alert(Alert.AlertType.ERROR, "Erro ao deletar o estilo.").show();
            }
        });
    }

    // ---------- navegação ----------

    private String origemRetorno = "inicial";

    public void setOrigemRetorno(String origem) {
        this.origemRetorno = origem;
    }

    @FXML
    private void voltarTela(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        String destino = "/telasFXML/telaInicial.fxml";
        if ("estilos".equalsIgnoreCase(origemRetorno)) {
            destino = TELA_LISTA;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(destino));
            Scene scene = new Scene(loader.load());
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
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