package controllers;

import dao.ObraDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import model.Autor;
import model.Obra;

import java.io.InputStream;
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

    // quem abre a tela chama isso, passando o autor que veio do banco
    public void setAutor(Autor autor) {
        String titulo = autor.getNome() + " (" + autor.getPeriodo() + ")";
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

    // a imagem fica em src/resources/images; o banco guarda só o nome do arquivo
    private void preencherImagem(Autor autor) {
        InputStream arquivo = null;
        if (autor.getImagem() != null) { // autor sem imagem no banco: imagem = NULL
            arquivo = getClass().getResourceAsStream("/resources/images/" + autor.getImagem());
        }
        if (arquivo != null) {
            imagemAutor.setImage(new Image(arquivo));
            // LIMITES PARA A FOTO NÃO ESTOURAR A TELA:
            imagemAutor.setFitWidth(700);   // Largura máxima fixa
            imagemAutor.setFitHeight(400);  // Altura máxima fixa
            imagemAutor.setPreserveRatio(true); // Mantém a proporção original sem distorcer
        } else {
            System.out.println("Imagem não encontrada para o autor: " + autor.getNome());
            imagemAutor.setImage(null); // sem imagem, mas a tela não quebra
        }
    }

    // o estilo do autor é o conjunto dos estilos das obras dele (sem repetir)
    private void preencherEstilo(List<Obra> obras) {
        Set<String> estilos = new LinkedHashSet<>(); // Set não guarda repetidos
        for (Obra obra : obras) {
            estilos.add(obra.getEstilo());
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
            InputStream arquivo = getClass().getResourceAsStream("/resources/images/" + obra.getImagem());
            if (arquivo != null) {
                imagem.setImage(new Image(arquivo));
            }

            Label nome = new Label(obra.getNome());
            nome.setStyle("-fx-text-fill: #ca5617; -fx-font-size: 22;");

            VBox cartao = new VBox(5, imagem, nome);
            cartao.setCursor(Cursor.HAND);
            int idObra = obra.getIdObra();
            cartao.setOnMouseClicked(e -> abrirObra(e, idObra)); // clicar no cartão abre a obra
            caixaObras.getChildren().add(cartao);
        }
    }

    // abre a tela única da obra (a mesma que a tela inicial usa)
    private void abrirObra(MouseEvent event, int idObra) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        try {
            Obra obra = new ObraDAO().buscarObraID(idObra);
            if (obra == null) {
                System.out.println("Obra " + idObra + " não encontrada no banco.");
                return;
            }
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaObra.fxml"));
            Scene scene = new Scene(loader.load());
            obraController controller = loader.getController();
            controller.setObra(obra);
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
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

    private String origemRetorno = "inicial"; // Padrão

    public void setOrigemRetorno(String origem) {
        this.origemRetorno = origem;
    }

    @FXML
    private void voltarTela(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        String destino = "/telasFXML/telaInicial.fxml"; // Padrão
        // Se veio do explorar, muda o destino para voltar para o explorar!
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
    // Mantemos esse caso algum botão específico do FXML chame explicitamente este nome,
    // mas o ideal é que o botão de voltar da tela do autor aponte para o 'voltarTela' acima.
    @FXML
    private void voltarTelaInicial(ActionEvent event) {
        voltarTela(event); // Redireciona para a mesma lógica inteligente
    }
}