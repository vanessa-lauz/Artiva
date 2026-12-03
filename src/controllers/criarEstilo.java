package controllers;

import dao.EstiloDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.stage.Window;
import model.Estilo;
import util.SeletorImagem;

public class criarEstilo {
    private static final String SEM_NIVEL = "(nenhum)";

    @FXML private Label lblTitulo, lblErro;
    @FXML private TextField txtNome, txtDescricao, txtPeriodo;
    @FXML private ComboBox<String> comboDificuldade;
    @FXML private ImageView imgEstilo;
    @FXML private Button btnSalvar, btnCancelar, btnEscolherIMG, btnRemoverIMG;

    private final EstiloDAO estiloDAO = new EstiloDAO();
    private Estilo estiloEmEdicao;      // null = criando
    private String imagemEscolhida;
    private Runnable aoConcluir;        // volta para a lista

    @FXML
    public void initialize() {
        comboDificuldade.getItems().addAll(SEM_NIVEL, "INICIANTE", "INTERMEDIARIO", "AVANÇADO");
        comboDificuldade.setPromptText("Opcional");

        btnSalvar.setOnAction(e -> aoSalvar());
        btnCancelar.setOnAction(e -> aoCancelar());
        btnEscolherIMG.setOnAction(e -> aoEscolherImagem());
        btnRemoverIMG.setOnAction(e -> aoRemoverImagem());
    }

    public void prepararCriacao(Runnable aoConcluir) {
        this.aoConcluir = aoConcluir;
        if (lblTitulo != null) lblTitulo.setText("Novo estilo");
    }

    public void prepararEdicao(Estilo estilo, Runnable aoConcluir) {
        this.aoConcluir = aoConcluir;
        this.estiloEmEdicao = estilo;
        if (lblTitulo != null) lblTitulo.setText("Editar estilo");

        txtNome.setText(estilo.getNome());
        txtDescricao.setText(estilo.getDescricao());       // null vira campo vazio
        txtPeriodo.setText(estilo.getPeriodo());

        String nivel = estilo.getNivelDificuldade();
        comboDificuldade.setValue(nivel == null || nivel.isBlank() ? null : nivel.trim().toUpperCase());

        imagemEscolhida = estilo.getImagem();
        imgEstilo.setImage(SeletorImagem.carregar(imagemEscolhida));
    }

    private void aoEscolherImagem() {
        Window janela = btnEscolherIMG.getScene().getWindow();
        String nome = SeletorImagem.escolherUma(janela);
        if (nome != null) {                                // null = cancelou
            imagemEscolhida = nome;
            imgEstilo.setImage(SeletorImagem.carregar(nome));
        }
    }

    private void aoRemoverImagem() {
        imagemEscolhida = null;
        imgEstilo.setImage(null);
    }

    private void aoSalvar() {
        if (txtNome.getText() == null || txtNome.getText().isBlank()) {
            avisar("O nome é obrigatório.");
            txtNome.requestFocus();
            return;
        }

        String nivel = comboDificuldade.getValue();
        if (SEM_NIVEL.equals(nivel)) nivel = null;         // "(nenhum)" vira vazio no banco

        int id = (estiloEmEdicao == null) ? 0 : estiloEmEdicao.getIdEstilo();
        Estilo estilo = new Estilo(id, txtNome.getText().trim(), txtDescricao.getText(),
                txtPeriodo.getText(), imagemEscolhida, nivel);

        boolean ok = (estiloEmEdicao == null) ? estiloDAO.criar(estilo) : estiloDAO.editar(estilo);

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