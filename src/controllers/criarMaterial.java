package controllers;

import dao.MaterialDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Window;
import model.Material;
import model.tipoMaterial;
import util.SeletorImagem;

import java.io.InputStream;

public class criarMaterial {
    @FXML private Label lblTitulo, lblErro;
    @FXML private TextInputControl txtNome, txtDescricao;
    @FXML private ComboBox<tipoMaterial> comboTipo;
    @FXML private ImageView imgMaterial;
    @FXML private Button btnSalvar, btnCancelar, btnEscolherIMG, btnRemoverIMG;

    private final MaterialDAO materialDAO = new MaterialDAO();
    private Material materialEmEdicao;         // null = criando
    private String caminhoImagem;
    private Image imagemPadrao;
    private Runnable aoConcluir;

    @FXML
    public void initialize() {
        InputStream is = getClass().getResourceAsStream("/resources/images/avatarBranco.png");
        if (is != null) imagemPadrao = new Image(is);

        comboTipo.getItems().addAll(tipoMaterial.values());      // era isto que estava comentado
        comboTipo.setPromptText("Opcional");

        btnSalvar.setOnAction(e -> aoSalvar());
        btnCancelar.setOnAction(e -> aoCancelar());
        btnEscolherIMG.setOnAction(e -> aoEscolherImagem());
        btnRemoverIMG.setOnAction(e -> aoRemoverImagem());
        mostrarImagem();
    }

    public void prepararCriacao(Runnable aoConcluir) {
        this.aoConcluir = aoConcluir;
        this.materialEmEdicao = null;
        txtNome.clear();
        txtDescricao.clear();
        comboTipo.setValue(null);
        caminhoImagem = null;
        mostrarImagem();
        if (lblTitulo != null) lblTitulo.setText("Novo material");
    }

    public void prepararEdicao(Material material, Runnable aoConcluir) {
        this.aoConcluir = aoConcluir;
        this.materialEmEdicao = material;
        if (lblTitulo != null) lblTitulo.setText("Editar material");

        txtNome.setText(material.getNome());
        txtDescricao.setText(material.getDescricao());
        comboTipo.setValue(material.getTipo());

        caminhoImagem = material.getImagem();
        mostrarImagem();
    }

    private void mostrarImagem() {
        Image imagem = (caminhoImagem == null) ? null : SeletorImagem.carregar(caminhoImagem);
        imgMaterial.setImage(imagem != null ? imagem : imagemPadrao);
    }

    private void aoEscolherImagem() {
        Window janela = btnEscolherIMG.getScene().getWindow();
        String imagem = SeletorImagem.escolherUma(janela);
        if (imagem != null) {                 // null = cancelou
            caminhoImagem = imagem;
            mostrarImagem();
        }
    }

    private void aoRemoverImagem() {
        caminhoImagem = null;
        mostrarImagem();
    }

    private void aoSalvar() {
        if (txtNome.getText() == null || txtNome.getText().isBlank()) {
            avisar("O nome é obrigatório.");
            txtNome.requestFocus();
            return;
        }
        String nome = txtNome.getText().trim();
        String descricao = txtDescricao.getText();
        tipoMaterial tipo = comboTipo.getValue();      // null = sem tipo

        boolean ok = (materialEmEdicao == null)
                ? materialDAO.criar(nome, descricao, tipo, caminhoImagem)
                : materialDAO.editar(materialEmEdicao.getIdMaterial(), nome, descricao, tipo, caminhoImagem);

        if (ok) {
            if (aoConcluir != null) aoConcluir.run();
        } else {
            avisar("Erro ao salvar material. Tente novamente.");
        }
    }

    private void aoCancelar() {
        if (aoConcluir != null) aoConcluir.run();
    }

    private void avisar(String mensagem) {
        new Alert(Alert.AlertType.WARNING, mensagem).show();
    }
}