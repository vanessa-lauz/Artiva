package controllers;

import dao.AutorDAO;
import dao.ObraDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.Scene;
import model.Autor;
import model.Obra;
import model.Pesquisa;
import util.Navegacao;
import util.SeletorImagem;
import util.trocaTela;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

// Controller da tela ÚNICA que serve para qualquer autor (telaAutor.fxml)
public class autorController {
    // cada fx:id abaixo precisa existir igual no telaAutor.fxml
    @FXML private Text textoNome;
    @FXML private ImageView imagemAutor;
    @FXML private Label labelNacionalidade;
    @FXML private Label labelEstilo;
    @FXML private Text textoBiografia;
    @FXML private HBox caixaObras; // aqui dentro entram os cartões da seção "Suas obras"
    @FXML private Button editAutor, excluirAutor;
    @FXML private TextField barraPesquisa;

    private Autor autorAtual;
    private Runnable aoVoltar;

    // quem abre a tela chama isso, passando o autor que veio do banco
    public void setAutor(Autor autor) {
        this.autorAtual = autor;
        String titulo = autor.getNome();
        if (autor.getPeriodo() != null && !autor.getPeriodo().isBlank()) {
            titulo += " (" + autor.getPeriodo() + ")";
        }
        textoNome.setText(titulo);
        ajustarTamanhoTitulo(titulo);
        preencherImagem(autor);
        labelNacionalidade.setText(autor.getNacionalidade());
        textoBiografia.setText(autor.getBiografia());

        // busca no banco TODAS as obras DESTE autor (pelo id_autor)
        List<Obra> obras = new ObraDAO().listarPorAutor(autor.getIdAutor());
        preencherEstilo(obras);
        preencherObras(obras);
    }

    private void preencherImagem(Autor autor) {
        Image img = SeletorImagem.carregar(autor.getImagem());
        if (img == null) {
            System.out.println("Imagem não encontrada para o autor: " + autor.getNome());
        }
        imagemAutor.setImage(img);
        imagemAutor.setFitWidth(700);
        imagemAutor.setFitHeight(400);
        imagemAutor.setPreserveRatio(true);
    }
    // o estilo do autor é o conjunto dos estilos das obras dele (sem repetir)
    private void preencherEstilo(List<Obra> obras) {
        Set<String> estilos = new LinkedHashSet<>(); // Set não guarda repetidos
        for (Obra obra : obras) {
            if (obra.getEstilo() != null) estilos.add(obra.getEstilo());
        }
        labelEstilo.setText(estilos.isEmpty() ? "-" : String.join(", ", estilos));
    }

    // monta um cartão (imagem + título) para cada obra e coloca na caixaObras
    private void preencherObras(List<Obra> obras) {
        caixaObras.getChildren().clear(); // limpa antes, para não acumular
        if (obras.isEmpty()) {
            caixaObras.getChildren().add(new Label("Nenhuma obra cadastrada ainda."));
            return;
        }
        for (Obra obra : obras) {
            ImageView imagem = new ImageView();
            imagem.setFitWidth(213);
            imagem.setFitHeight(150);
            imagem.setPreserveRatio(true);
            imagem.setImage(SeletorImagem.carregar(obra.getImagem()));

            Label nome = new Label(obra.getNome());
            nome.setStyle("-fx-text-fill: #ca5617; -fx-font-size: 22;");

            VBox cartao = new VBox(5, imagem, nome);
            cartao.setCursor(Cursor.HAND);
            int idObra = obra.getIdObra();
            cartao.setOnMouseClicked(e -> abrirObra(e, idObra)); // clicar no cartão abre a obra
            caixaObras.getChildren().add(cartao);
        }
    }

    // obra do autor: o voltar da obra devolve para este autor
    private void abrirObra(MouseEvent event, int idObra) {
        Obra obra = new ObraDAO().buscarObraID(idObra);
        if (obra == null) {
            System.out.println("Obra " + idObra + " não encontrada no banco.");
            return;
        }
        Scene cena = ((Node) event.getSource()).getScene();
        Parent telaAutor = cena.getRoot();
        Runnable voltar = () -> cena.setRoot(telaAutor);
        trocaTela.<obraController>trocarTela(cena, "/telasFXML/telaObra.fxml",
                ctrl -> ctrl.prepararTela(obra, voltar));
    }


    // mesma ideia do título da obra: diminui a fonte até caber em uma linha
    private void ajustarTamanhoTitulo(String titulo) {
        String familia = textoNome.getFont().getFamily();
        double tamanho = 64;
        double larguraMaxima = 690;
        Text medidor = new Text(titulo);
        while (tamanho > 36) {
            medidor.setFont(Font.font(familia, tamanho));
            if (medidor.getLayoutBounds().getWidth() <= larguraMaxima) {
                break;
            }
            tamanho -= 2;
        }
        textoNome.setFont(Font.font(familia, tamanho));
    }

    public void prepararTela(Autor autor, Runnable aoVoltar) {
        this.aoVoltar = aoVoltar;
        setAutor(autor);
    }

    @FXML
    private void voltarTela(ActionEvent event) {
        if (aoVoltar != null) {          // aberto por uma lista: volta para a tela geral
            aoVoltar.run();
            return;
        }
        // quem ainda abre pelo setOrigemRetorno continua funcionando como antes
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        String destino = "/telasFXML/telaInicial.fxml";
        if ("explorar".equalsIgnoreCase(origemRetorno)) {
            destino = "/telasFXML/telaExplorar.fxml";
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(destino));
            Scene scene = new Scene(loader.load());
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------- CRUD: abrir formulário, editar e deletar ----------

    // autor == null: criar. origem: qualquer botão da tela atual (para achar a Scene)
    private void criarAutor(Autor autor, Node origem) {
        Scene cena = origem.getScene();
        Runnable voltar = () -> trocaTela.<Object>trocarTela(cena, "/telasFXML/telaExplorar.fxml", null);
        trocaTela.<criarAutor>trocarTela(cena, "/telasFXML/criar+editarAutor.fxml", ctrl -> {
            if (autor == null) ctrl.prepararCriacao(voltar);
            else ctrl.prepararEdicao(autor, voltar);
        });
    }

    // editar: ao salvar ou cancelar, volta para este detalhe já atualizado
    private void editarAutorAtual() {
        if (autorAtual == null) return;
        Scene cena = editAutor.getScene();
        Parent telaDetalhe = cena.getRoot();
        int id = autorAtual.getIdAutor();
        Autor completo = new AutorDAO().buscarPorId(id);
        Runnable concluir = () -> {
            cena.setRoot(telaDetalhe);
            Autor atualizado = new AutorDAO().buscarPorId(id);
            if (atualizado != null) prepararTela(atualizado, aoVoltar);
        };
        trocaTela.<criarAutor>trocarTela(cena, "/telasFXML/criar+editarAutor.fxml",
                ctrl -> ctrl.prepararEdicao(completo != null ? completo : autorAtual, concluir));
    }

    private void deletarAutorAtual() {
        if (aoVoltar != null) aoVoltar.run();// volta para a tela de onde veio
        Alert conf = new Alert(Alert.AlertType.CONFIRMATION,
                "Deletar o autor \"" + autorAtual.getNome() + "\"?", ButtonType.YES, ButtonType.NO);
        conf.showAndWait().filter(b -> b == ButtonType.YES).ifPresent(b -> {
            if (new AutorDAO().deletar(autorAtual.getIdAutor())) {
                trocaTela.<Object>trocarTela(excluirAutor.getScene(), "/telasFXML/telaExplorar.fxml", null);
            } else Navegacao.irPara(excluirAutor, Navegacao.TELA_AUTORES);            // aberto pela tela inicial ou por uma obra
        });
    }

    private void abrirResultado(Pesquisa selecionado) {
        Object item = selecionado.getItemOriginal();
        Scene cena = barraPesquisa.getScene();
        System.out.println(">>> abrirResultado novo rodou");

        if (item instanceof Autor) {
            Autor autor = (Autor) item;
            trocaTela.trocarTela(cena, "/telasFXML/telaAutor.fxml", (autorController c) -> {
                c.setAutor(autor);   // AJUSTE: nome do metodo que recebe o autor
            });
        }
    }

    @FXML
    public void initialize() {
        try {
            if (editAutor != null) editAutor.setOnAction(e -> editarAutorAtual());
            if (excluirAutor != null) excluirAutor.setOnAction(e -> deletarAutorAtual());
        } catch (Exception e) {
            e.printStackTrace();
            if (textoNome != null) {
                textoNome.setText("Erro ao carregar os autores.");
            }
        }
        System.out.println("telaAutor -> editAutor=" + editAutor + " | excluirAutor=" + excluirAutor);
    }

    // ---------- navegação ----------

    private String origemRetorno = "inicial";

    public void setOrigemRetorno(String origem) {
        this.origemRetorno = origem;
    }

    // Mantemos esse caso algum botão específico do FXML chame explicitamente este nome,
    // mas o ideal é que o botão de voltar da tela do autor aponte para o 'voltarTela' acima.
    @FXML
    private void voltarTelaInicial(ActionEvent event) {
        voltarTela(event); // Redireciona para a mesma lógica inteligente
    }
}