package controllers;

import dao.MaterialDAO;
import dao.ObraDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import dao.AutorDAO;
import model.Autor;
import model.Material;
import model.Obra;
import util.Navegacao;
import util.SeletorImagem;
import util.trocaTela;

import java.io.InputStream;

// Controller da tela ÚNICA que serve para qualquer obra (telaObra.fxml)
public class obraController {
    // cada fx:id abaixo precisa existir igual no telaObra.fxml
    @FXML private ImageView imagemObra;
    @FXML private Text textoNome;
    @FXML private Label labelAutor;
    @FXML private Label labelTecnica;
    @FXML private Label labelEstilo;
    @FXML private Label labelDificuldade;
    @FXML private Text textoDescricao;

    @FXML private Button editObra, excluirObra;
    private Runnable aoVoltar;
    private Obra obraAtual; // guarda a obra mostrada, para saber qual é o autor dela

    @FXML
    public void initialize() {
        if (editObra != null) editObra.setOnAction(e -> editarObraAtual());
        if (excluirObra != null) excluirObra.setOnAction(e -> excluirObraAtual());
    }

    // usado pelas telas que sabem para onde voltar (lista de obras, técnica, autor...)
    public void prepararTela(Obra obra, Runnable aoVoltar) {
        this.aoVoltar = aoVoltar;
        setObra(obra);
    }
        // quem abre a tela chama isso, passando a obra que veio do banco
    public void setObra(Obra obra) {
        this.obraAtual = obra;
        System.out.println("Obra recebida: " + obra.getNome());
        System.out.println("textoNome: " + textoNome);
        String titulo = obra.getNome() + " - " + obra.getAno();
        textoNome.setText(titulo);
        ajustarTamanhoTitulo(titulo); // título longo: diminui a fonte para caber em UMA linha
        labelAutor.setText(obra.getNomeAutor());
        labelTecnica.setText(obra.getTecnica());
        labelEstilo.setText(obra.getEstilo());
        labelDificuldade.setText(obra.getDificuldade());
        textoDescricao.setText(obra.getDescricao());

        Image imagem = SeletorImagem.carregar(obra.getImagem());
        if (imagem != null) {
            imagemObra.setImage(imagem);
        } else {
            System.out.println("Imagem não encontrada: " + obra.getImagem());
            imagemObra.setImage(null);
        }
    }

    // clique no nome do autor: o voltar do autor devolve para esta obra
    @FXML
    private void abrirAutor(MouseEvent event) {
        Autor autor = new AutorDAO().buscarPorId(obraAtual.getIdAutor());
        if (autor == null) {
            System.out.println("Autor " + obraAtual.getIdAutor() + " não encontrado no banco.");
            return;
        }
        Scene cena = ((Node) event.getSource()).getScene();
        Parent telaObra = cena.getRoot();
        Runnable voltar = () -> cena.setRoot(telaObra);
        trocaTela.<autorController>trocarTela(cena, "/telasFXML/telaAutor.fxml",
                ctrl -> ctrl.prepararTela(autor, voltar));
    }

    private void editarObraAtual() {
        if (obraAtual == null) return;
        Scene cena = textoNome.getScene();
        Parent telaDetalhe = cena.getRoot();
        int id = obraAtual.getIdObra();
        Obra completa = new ObraDAO().buscarObraID(id);
        Runnable concluir = () -> {
            cena.setRoot(telaDetalhe);
            Obra atualizada = new ObraDAO().buscarObraID(id);
            if (atualizada != null) prepararTela(atualizada, aoVoltar);    // atualiza esta mesma tela
        };
        trocaTela.<criarObra>trocarTela(cena, "/telasFXML/criar+editarObras.fxml",
                ctrl -> ctrl.prepararEdicao(completa != null ? completa : obraAtual, concluir));
    }

    private void excluirObraAtual() {
        if (obraAtual == null) return;
        Alert conf = new Alert(Alert.AlertType.CONFIRMATION,
                "Excluir a obra \"" + obraAtual.getNome() + "\"?", ButtonType.YES, ButtonType.NO);
        conf.showAndWait().filter(b -> b == ButtonType.YES).ifPresent(b -> {
            if (new ObraDAO().deletar(obraAtual.getIdObra())) irParaTelaAnterior(textoNome);
            else new Alert(Alert.AlertType.ERROR, "Não foi possível excluir a obra.").show();
        });
    }

    // o FXML chama este nome; ele volta para a tela anterior (lista, técnica, autor ou tela inicial)
    @FXML
    private void voltarTelaInicial(ActionEvent event) {
        irParaTelaAnterior((Node) event.getSource());
    }

    // Mede o título e vai diminuindo a fonte até ele caber na largura da coluna.
    // Assim todas as obras ocupam a mesma altura e o resto da tela não se desloca.
    private void ajustarTamanhoTitulo(String titulo) {
        String familia = textoNome.getFont().getFamily();
        double tamanho = 64;          // tamanho original do FXML
        double larguraMaxima = 663;   // mesma largura do texto da descrição (wrappingWidth do FXML)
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

    /*public void setObra(Obra obra) {
        // busca de novo no banco, para mostrar sempre os dados e a imagem atuais
        Obra obra1 = new ObraDAO().buscarObraID(obra.getIdObra());
        this.obraAtual = (obra1 != null) ? obra1 :   obra1;

        textoNome.setText(obraAtual.getNome());
        if (labelEstilo != null) {
            labelEstilo.setText(obraAtual.getEstilo() == null ? "" : obraAtual.getEstilo());
        }
        preencherImagem(obraAtual);
        //preencherObras(materialAtual);
        //colocarMoldura();
        textoDescricao.setText(obraAtual.getDescricao() == null ? "" : obraAtual.getDescricao());
    }*/

    private void preencherImagem(Obra obra) {
        Image img = SeletorImagem.carregar(obra.getImagem());
        if (img == null && obra.getImagem() != null && !obra.getImagem().isBlank()) {
            System.out.println("Imagem não encontrada para a obra: " + obra.getNome());
        }
        imagemObra.setImage(img);                        // null = sem imagem, mas a tela não quebra
    }

    private void irParaTelaAnterior(Node origem) {
        if (aoVoltar != null) aoVoltar.run();               // volta para quem abriu
        else Navegacao.voltarParaInicio(origem);            // aberta pela tela inicial: volta para ela
    }

}