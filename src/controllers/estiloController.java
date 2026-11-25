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
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import model.Autor;
import model.Estilo;
import model.Obra;


import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;


public class estiloController {
    private static final int COLUNAS = 3;                   // 3 cartões por linha (maiores para previews)
    private static final int LINHAS = 2;                    // 2 linhas por página
    private static final int POR_PAGINA = COLUNAS * LINHAS; // 6 cartões por página
    private static final double MOLDURA_DETALHE = 440; // largura da moldura na tela de um estilo
    private boolean molduraColocada = false;


    @FXML private VBox obraFrame;
    @FXML private Text txtNome;
    @FXML private ImageView imgEstilo;
    @FXML private Text txtDescricao;
    @FXML private HBox caixaObras;
    @FXML private FlowPane areaCartoes;
    @FXML private Button botaoAnterior;
    @FXML private Button botaoProximo;
    @FXML private Label labelNivel;


    private List<Object> listaEstilos = new ArrayList<>();
    private int paginaAtual = 0;
    private Image imgMoldura;
    private String nivelUsuario = "INICIANTE"; // Nível temporário para testes


    public void setEstilo(Estilo estilo) {
        String nome = estilo.getNome();           //+ " (" + estilo.getPeriodo() + ")";
        txtNome.setText(nome);
        preencherImagem(estilo);
        preencherObras(estilo);
        colocarMoldura();
        txtDescricao.setText(estilo.getDescricao());


        // busca no banco TODAS as obras DESTE autor (pelo id_autor)
      /* List<Obra> obras = new ObraDAO().listarPorAutor(estilo.getIdEstilo());
       preencherEstilo(estilo);
       preencherObras(estilo);*/
    }


    private void preencherImagem(Estilo estilo) {
        InputStream arquivo = null;
        if (estilo.getImagem() != null) { // estilo sem imagem no banco: imagem = NULL
            arquivo = getClass().getResourceAsStream("/resources/images/" + estilo.getImagem());
        }
        if (arquivo != null) {
            imgEstilo.setImage(new Image(arquivo));
        } else {
            System.out.println("Imagem não encontrada para o autor: " + estilo.getNome());
            imgEstilo.setImage(null); // sem imagem, mas a tela não quebra
        }
    }


    @FXML
    public void initialize() {
        System.out.println("TELA ESTILOS CARREGADA!");
        try {
            imgMoldura = new Image(getClass().getResourceAsStream("/resources/images/moldura.png"));
            criarEstilos();
            filtrarEExibirPagina();
        } catch (Exception e) {
            e.printStackTrace();
            if (labelNivel != null) {
                labelNivel.setText("Erro ao carregar os estilos.");
            }
        }
    }


    private void criarEstilos() throws Exception {
        EstiloDAO dao = new EstiloDAO();
        listaEstilos.clear();
        listaEstilos.addAll(dao.listarEstilos());


        // Classes utilizadas para criar e associar materiais
        Class<?> classeMaterial = Class.forName("model.Material");
        Class<?> classeTipoMaterial = Class.forName("model.tipoMaterial");
        Class<?> classeEstilo = Class.forName("model.Estilo");


        java.lang.reflect.Constructor<?> construtorMaterial =
                classeMaterial.getConstructor(String.class, String.class, classeTipoMaterial);
        Method adicionarMaterial = classeEstilo.getMethod("adicionarMaterial", classeMaterial);
        Method getNome = classeEstilo.getMethod("getNome");
        System.out.println("DEBUG - Total de estilos vindos do DAO: " + listaEstilos.size());
        for (Object estilo : listaEstilos) {
            String nomeEstilo = getNome.invoke(estilo).toString();
            switch (nomeEstilo) {
                case "Pop Art":
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Tinta guache", "Tinta para pintura.", null));
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Papel Canson", "Papel para desenho.", null));
                    break;
                case "Cubismo":
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Lápis grafite", "Material para esboços.", null));
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Régua", "Auxilia na construção das formas.", null));
                    break;
                case "Arte Naïf":
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Tintas acrílicas", "Tintas para pintura.", null));
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Pincéis", "Instrumentos para pintura.", null));
                    break;
                case "Arte Metafísica":
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Tela", "Superfície para pintura.", null));
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Tinta a óleo", "Material para pintura.", null));
                    break;
                case "Expressionismo":
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Tinta guache", "Material para pintura.", null));
                    break;
                case "Impressionismo":
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Tintas a óleo", "Tintas para pintura.", null));
                    break;
                case "Surrealismo":
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Lápis de cor", "Material para ilustração.", null));
                    break;
                case "Romantismo":
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Tela", "Superfície para pintura.", null));
                    break;
            }
        }
    }


    private List<Object> obterEstilosFiltrados() throws Exception {
        List<Object> filtrados = new ArrayList<>();
        String nivelSelecionado = nivelUsuario.trim().toUpperCase();


        if (labelNivel != null) {
            labelNivel.setText("Seu nível: " + nivelSelecionado);
        }


        for (Object estilo : listaEstilos) {
            Method getNivel = estilo.getClass().getMethod("getNivelDificuldade");
            String nivelDoEstilo = getNivel.invoke(estilo).toString().trim().toUpperCase();
            if (nivelDoEstilo.equals(nivelSelecionado)) {
                filtrados.add(estilo);
            }
        }
        return filtrados;
    }


    // Embrulha a imagem do estilo num StackPane com a moldura por cima
    private void colocarMoldura() {
        // não faz nada se já foi feito, ou se a imagem já está dentro de um StackPane
        if (molduraColocada || !(imgEstilo.getParent() instanceof Pane)
                || imgEstilo.getParent() instanceof StackPane) {
            return;
        }
        Pane pai = (Pane) imgEstilo.getParent();   // a caixa onde a imagem está hoje
        int posicao = pai.getChildren().indexOf(imgEstilo);


        double larguraAbertura = MOLDURA_DETALHE * 0.803;
        double alturaAbertura = MOLDURA_DETALHE * 1219.0 / 989 * 0.84;
        double sobra = 1.04; // a imagem fica 4% maior que a abertura
        imgEstilo.setFitWidth(larguraAbertura * sobra);
        imgEstilo.setFitHeight(alturaAbertura * sobra);
        imgEstilo.setPreserveRatio(false); // preenche a área toda




        ImageView moldura = new ImageView(imgMoldura);
        moldura.setFitWidth(MOLDURA_DETALHE);
        moldura.setPreserveRatio(true);


        StackPane quadro = new StackPane();
        quadro.setLayoutX(imgEstilo.getLayoutX()); // o quadro assume a posição da imagem
        quadro.setLayoutY(imgEstilo.getLayoutY());


        pai.getChildren().remove(imgEstilo);        // 1) tira a imagem do lugar
        quadro.getChildren().addAll(imgEstilo, moldura); // 2) imagem embaixo, moldura por cima
        pai.getChildren().add(posicao, quadro);     // 3) põe o quadro no mesmo lugar
        molduraColocada = true;
    }


    private void filtrarEExibirPagina() {
        areaCartoes.getChildren().clear();
        try {
            List<Object> estilosFiltrados = obterEstilosFiltrados();


            if (estilosFiltrados.isEmpty()) {
                areaCartoes.getChildren().add(new Label("Nenhum estilo encontrado para este nível."));
                if (botaoAnterior != null) botaoAnterior.setDisable(true);
                if (botaoProximo != null) botaoProximo.setDisable(true);
                return;
            }


            int inicio = paginaAtual * POR_PAGINA;
            int fim = Math.min(inicio + POR_PAGINA, estilosFiltrados.size());


            for (int i = inicio; i < fim; i++) {
                areaCartoes.getChildren().add(criarCartao((Estilo) estilosFiltrados.get(i)));
            }


            if (botaoAnterior != null) botaoAnterior.setDisable(paginaAtual == 0);
            if (botaoProximo != null) botaoProximo.setDisable(fim >= estilosFiltrados.size());


        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Monta o cartão grande com a moldura e a plaquinha com o nome do estilo
    private StackPane criarCartao(Estilo estilo) throws Exception {
        Method getNome = estilo.getClass().getMethod("getNome");
        Method getImagem = null;
        try {
            getImagem = estilo.getClass().getMethod("getImagem"); // Se houver atributo de imagem no Estilo
        } catch (NoSuchMethodException ignored) {}


        ImageView preview = new ImageView();
        preview.setFitWidth(240);   // Tamanho maior ajustado para os 4 previews de obras
        preview.setFitHeight(300);
        preview.setPreserveRatio(true);


        String nomeArquivoImagem = null;
        if (getImagem != null) {
            Object imgRetorno = getImagem.invoke(estilo);
            if (imgRetorno != null) nomeArquivoImagem = imgRetorno.toString();
        }


        if (nomeArquivoImagem != null && !nomeArquivoImagem.isEmpty()) {
            InputStream arquivo = getClass().getResourceAsStream("/resources/images/" + nomeArquivoImagem);
            if (arquivo != null) {
                preview.setImage(new Image(arquivo));
            } else {
                System.out.println("Imagem de preview não encontrada: " + nomeArquivoImagem);
            }
        }


        ImageView moldura = new ImageView(imgMoldura);
        moldura.setFitWidth(290); // Moldura proporcionalmente maior para o cartão grande
        moldura.setPreserveRatio(true);


        StackPane quadro = new StackPane(preview, moldura);
        quadro.setStyle("-fx-background-color: #FFF8F0; -fx-background-radius: 18;"
                + "-fx-border-color: #E8D9C8; -fx-border-radius: 18; -fx-padding: 20;");


        Label nome = new Label(getNome.invoke(estilo).toString());
        nome.setStyle("-fx-background-color: #F3E3CC; -fx-border-color: #E0C9A6;"
                + "-fx-text-fill: #B8702E; -fx-font-family: 'Cormorant Garamond';"
                + "-fx-font-size: 24; -fx-font-weight: bold; -fx-padding: 2 10 2 10;"
                + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 5, 0, 0, 2);");
        nome.setTranslateY(16); // Posiciona a plaquinha flutuando na parte inferior


        StackPane cartao = new StackPane(quadro, nome);
        StackPane.setAlignment(nome, Pos.BOTTOM_CENTER);
        cartao.setCursor(Cursor.HAND);
        cartao.setOnMouseClicked(e -> abrirEstilo(e, estilo));
        return cartao;
    }


    private void abrirEstilo(MouseEvent event, Object estilo) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaEstilo.fxml"));
            Scene scene = new Scene(loader.load());
            estiloController controller = loader.getController();
            controller.setEstilo((Estilo) estilo);
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void preencherObras(Estilo estilo) {
        caixaObras.getChildren().clear();
        caixaObras.setSpacing(100);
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


        if (obra.getImagem() != null) {
            InputStream arquivo = getClass().getResourceAsStream("/resources/images/" + obra.getImagem());
            if (arquivo != null) {
                img.setImage(new Image(arquivo));
            } else {
                System.out.println("Imagem da obra não encontrada: " + obra.getImagem());
            }
        }
        Label nomeObra = new Label(obra.getNome());
        nomeObra.setWrapText(true);
        nomeObra.setMinHeight(Region.USE_PREF_SIZE);
        nomeObra.setMaxWidth(30);
        nomeObra.setTextAlignment(TextAlignment.CENTER);
        nomeObra.getStyleClass().add("nomeVbox");


        obraFrame = new VBox(8, img, nomeObra);
        obraFrame.setAlignment(Pos.CENTER);
        return obraFrame;
    }




    @FXML
    private void proximaPagina() {
        paginaAtual++;
        //filtrarEExibirPagina();
    }


    @FXML
    private void paginaAnterior() {
        paginaAtual--;
        //filtrarEExibirPagina();
    }


    private String origemRetorno = "inicial"; // Padrão


    public void setOrigemRetorno(String origem) {
        this.origemRetorno = origem;
    }


    @FXML
    private void voltarTela(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        String destino = "/telasFXML/telaInicial.fxml"; // Padrão
        // Se veio do estilos, muda o destino para voltar para o estilos!
        if ("estilos".equalsIgnoreCase(origemRetorno)) {
            destino = "/telasFXML/telaEstilos.fxml";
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
