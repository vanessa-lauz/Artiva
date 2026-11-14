package controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import dao.AutorDAO;
import model.Autor;
import model.Obra;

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

    private Obra obraAtual; // guarda a obra mostrada, para saber qual é o autor dela

    // quem abre a tela chama isso, passando a obra que veio do banco
    public void setObra(Obra obra) {
        this.obraAtual = obra;
        String titulo = obra.getNome() + " - " + obra.getAno();
        textoNome.setText(titulo);
        ajustarTamanhoTitulo(titulo); // título longo: diminui a fonte para caber em UMA linha
        labelAutor.setText(obra.getNomeAutor());
        labelTecnica.setText(obra.getTecnica());
        labelEstilo.setText(obra.getEstilo());
        labelDificuldade.setText(obra.getDificuldade());
        textoDescricao.setText(obra.getDescricao());

        // a imagem fica em src/resources/images; o banco guarda só o nome do arquivo
        InputStream arquivo = getClass().getResourceAsStream("/resources/images/" + obra.getImagem());
        if (arquivo != null) {
            imagemObra.setImage(new Image(arquivo));
        } else {
            System.out.println("Imagem não encontrada: " + obra.getImagem());
            imagemObra.setImage(null); // sem imagem, mas a tela não quebra
        }
    }

    // chamado ao clicar no nome do autor: usa o idAutor para buscar o autor no banco
    @FXML
    private void abrirAutor(MouseEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        try {
            Autor autor = new AutorDAO().buscarPorId(obraAtual.getIdAutor());
            if (autor == null) {
                System.out.println("Autor " + obraAtual.getIdAutor() + " não encontrado no banco.");
                return;
            }
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaAutor.fxml"));
            Scene scene = new Scene(loader.load());
            autorController controller = loader.getController();
            controller.setAutor(autor);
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
}