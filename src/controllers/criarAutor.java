package controllers;

import dao.AutorDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Window;
import model.Autor;
import util.SeletorImagem;

import java.io.InputStream;

public class criarAutor {
    @FXML private Label lblTitulo, lblErro;
    @FXML private TextField txtNome, txtPeriodo, txtNacionalidade, txtBiografia;
    @FXML private ImageView imgAutor;
    @FXML private Button btnSalvar, btnCancelar, btnEscolherIMG, btnRemoverIMG;

    private final AutorDAO autorDAO = new AutorDAO();
    private Autor autorEmEdicao;        // null = criando
    private String imagemEscolhida;
    private Runnable aoConcluir;
    private Image avatarPadrao;

    @FXML
    public void initialize() {
        InputStream is = getClass().getResourceAsStream("/resources/images/avatarBranco.png");
        if (is != null) avatarPadrao = new Image(is);
        btnSalvar.setOnAction(e -> aoSalvar());
        btnCancelar.setOnAction(e -> aoCancelar());
        btnEscolherIMG.setOnAction(e -> aoEscolherImagem());
        btnRemoverIMG.setOnAction(e -> aoRemoverImagem());
    }

    public void prepararCriacao(Runnable aoConcluir) {
        this.aoConcluir = aoConcluir;
        if (lblTitulo != null) lblTitulo.setText("Novo autor");
    }

    public void prepararEdicao(Autor autor, Runnable aoConcluir) {
        this.aoConcluir = aoConcluir;
        this.autorEmEdicao = autor;
        if (lblTitulo != null) lblTitulo.setText("Editar autor");
        txtNome.setText(autor.getNome());
        txtBiografia.setText(autor.getBiografia());          // null vira campo vazio
        txtPeriodo.setText(autor.getPeriodo());
        txtNacionalidade.setText(autor.getNacionalidade());
        imagemEscolhida = autor.getImagem();
        mostrarImagem();
    }

    private void mostrarImagem() {
        Image img = SeletorImagem.carregar(imagemEscolhida);
        imgAutor.setImage(img != null ? img : avatarPadrao);
    }

    private void aoEscolherImagem() {
        Window janela = btnEscolherIMG.getScene().getWindow();
        String nome = SeletorImagem.escolherUma(janela);
        if (nome != null) {                                  // null = cancelou
            imagemEscolhida = nome;
            mostrarImagem();
        }
    }

    private void aoRemoverImagem() {
        imagemEscolhida = null;
        mostrarImagem();
    }

    private void aoSalvar() {
        System.out.println("ao Salvar chamado");
        if (txtNome.getText() == null || txtNome.getText().isBlank()) {
            avisar("O nome é obrigatório.");
            txtNome.requestFocus();
            return;
        }
        int id = (autorEmEdicao == null) ? 0 : autorEmEdicao.getIdAutor();
        Autor autor = new Autor(id, txtNome.getText().trim(), txtBiografia.getText(),
                txtPeriodo.getText(), txtNacionalidade.getText(), imagemEscolhida);

        boolean ok = (autorEmEdicao == null) ? autorDAO.criar(autor) : autorDAO.editar(autor);

        if (ok) {
            if (aoConcluir != null) aoConcluir.run();
        } else {
            avisar("Erro ao salvar. Tente novamente.");
        }
    }

    private void aoCancelar() {
        if (aoConcluir != null) aoConcluir.run();
    }

    private void avisar(String mensagem) {
        if (lblErro != null) lblErro.setText(mensagem);
        else new Alert(Alert.AlertType.WARNING, mensagem).show();
    }
}