package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import javafx.scene.image.Image;

public class telaObraController {
    @FXML
    private Label labelTitulo;
    @FXML
    private Label labelAutor;
    @FXML
    private ImageView imagemObra;
    @FXML
    private Text textoDescricao;
    @FXML
    private Button botaoDetalhes;
    public void setDados(String titulo, String autor, String descricao, Image imagem) {
        labelTitulo.setText(titulo);
        labelAutor.setText(autor);
        textoDescricao.setText(descricao);
        imagemObra.setImage(imagem);
    }
}