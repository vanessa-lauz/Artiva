package controllers;

import dao.TecnicaDAO;
import model.Tecnica;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Window;

import util.SeletorImagem;

import java.io.InputStream;

public class criarTecnica {

    @FXML private TextField txtNome, txtDescricao;

    @FXML private ImageView imgTecnica;

    @FXML private Button btnSalvar, btnCancelar, btnEscolherIMG, btnRemoverIMG;

    private final TecnicaDAO tecnicaDAO = new TecnicaDAO();

    private Tecnica tecnicaEmEdicao;
    private String caminhoImagem;
    private Runnable aoConcluir;
    private Image imagemPadrao;

    @FXML
    public void initialize() {
        // Imagem padrão
        InputStream is = getClass().getResourceAsStream(
                "/resources/images/avatarBranco.png"
        );
        if (is != null) {
            imagemPadrao = new Image(is);
        }
        // Configurar botões
        btnSalvar.setOnAction(e -> aoSalvar());
        btnCancelar.setOnAction(e -> aoCancelar());
        btnEscolherIMG.setOnAction(e -> aoEscolherImagem());
        btnRemoverIMG.setOnAction(e -> aoRemoverImagem());

        mostrarImagem();
    }

    public void prepararCriacao(Runnable aoConcluir) {
        this.aoConcluir = aoConcluir;
        this.tecnicaEmEdicao = null;

        txtNome.clear();
        txtDescricao.clear();

        caminhoImagem = null;
        mostrarImagem();
    }

    // Preparar edição
    public void prepararEdicao(Tecnica tecnica, Runnable aoConcluir) {

        this.aoConcluir = aoConcluir;
        this.tecnicaEmEdicao = tecnica;

        txtNome.setText(tecnica.getNome());
        txtDescricao.setText(tecnica.getDescricao());

        caminhoImagem = tecnica.getImagem();
        mostrarImagem();
    }

    // Exibir imagem
    private void mostrarImagem() {
        Image imagem = caminhoImagem == null
                ? null
                : SeletorImagem.carregar(caminhoImagem);
        imgTecnica.setImage(imagem != null ? imagem : imagemPadrao);
    }

    // Escolher imagem
    private void aoEscolherImagem() {
        Window janela = btnEscolherIMG.getScene().getWindow();
        String imagem = SeletorImagem.escolherUma(janela);

        if (imagem != null) {
            caminhoImagem = imagem;
            mostrarImagem();
        }
    }

    // Remover imagem
    private void aoRemoverImagem() {
        caminhoImagem = null;
        mostrarImagem();
    }

    // Salvar ou editar
    private void aoSalvar() {
        if (txtNome.getText() == null ||txtNome.getText().isBlank()) {

            avisar("O nome é obrigatório.");
            txtNome.requestFocus();
            return;
        }
        String nome = txtNome.getText().trim();
        String descricao = txtDescricao.getText();

        boolean ok;

        if (tecnicaEmEdicao == null) {
            ok = tecnicaDAO.criar(
                    nome,
                    descricao,
                    caminhoImagem
            );

        } else {

            ok = tecnicaDAO.editar(
                    tecnicaEmEdicao.getIdTecnica(),
                    nome,
                    descricao,
                    caminhoImagem
            );
        }

        if (ok) {
            if (aoConcluir != null) {
                aoConcluir.run();
            }

        } else {
            avisar("Erro ao salvar técnica. Tente novamente.");
        }
    }

    // Cancelar
    private void aoCancelar() {
        if (aoConcluir != null) {
            aoConcluir.run();
        }
    }

    // Mensagem
    private void avisar(String mensagem) {
        new Alert(
                Alert.AlertType.WARNING,
                mensagem
        ).show();
    }
}
