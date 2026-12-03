
package controllers;

import dao.ObraDAO;
import dao.AutorDAO;
import dao.EstiloDAO;
import dao.TecnicaDAO;

import model.Obra;
import model.Autor;
import model.Estilo;
import model.Tecnica;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Window;
import javafx.util.StringConverter;

import util.SeletorImagem;

import java.io.InputStream;
import java.util.List;

public class criarObra {

    @FXML private Label lblTitulo, lblErro;
    @FXML private TextInputControl txtNome, txtDescricao, txtAno;

    @FXML private ComboBox<String> comboNivel;
    @FXML private ComboBox<Autor> comboAutor;
    @FXML private ComboBox<Tecnica> comboTecnica;
    @FXML private ComboBox<Estilo> comboEstilo;

    @FXML private ImageView imgObra;

    @FXML private Button addObra, editObra, excluirObra, btnSalvar, btnCancelar, btnEscolherIMG, btnRemoverIMG;

    private final ObraDAO obraDAO = new ObraDAO();
    private final AutorDAO autorDAO = new AutorDAO();
    private final EstiloDAO estiloDAO = new EstiloDAO();
    private final TecnicaDAO tecnicaDAO = new TecnicaDAO();

    private Obra obraEmEdicao;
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
        // Carregar dificuldades
        comboNivel.getItems().addAll(
                "Iniciante",
                "Intermediário",
                "Avançado"
        );
        // Carregar autores
        comboAutor.getItems().addAll(autorDAO.listarAutores());

        // Carregar estilos
        comboEstilo.getItems().addAll(estiloDAO.listarEstilos());

        // Carregar técnicas
        comboTecnica.getItems().addAll(tecnicaDAO.listarTodas());

        // Exibir nomes nos ComboBoxes
        comboAutor.setConverter(new StringConverter<>() {
            @Override
            public String toString(Autor autor) {
                return autor == null ? "" : autor.getNome();
            }

            @Override
            public Autor fromString(String texto) {
                return null;
            }
        });

        comboEstilo.setConverter(new StringConverter<>() {
            @Override
            public String toString(Estilo estilo) {
                return estilo == null ? "" : estilo.getNome();
            }

            @Override
            public Estilo fromString(String texto) {
                return null;
            }
        });

        comboTecnica.setConverter(new StringConverter<>() {
            @Override
            public String toString(Tecnica tecnica) {
                return tecnica == null ? "" : tecnica.getNome();
            }

            @Override
            public Tecnica fromString(String texto) {
                return null;
            }
        });

        // Configurar botões
        btnSalvar.setOnAction(e -> aoSalvar());
        btnCancelar.setOnAction(e -> aoCancelar());
        btnEscolherIMG.setOnAction(e -> aoEscolherImagem());
        btnRemoverIMG.setOnAction(e -> aoRemoverImagem());

        mostrarImagem();
    }


    // Preparar tela para criar uma obra
    public void prepararCriacao(Runnable aoConcluir) {
        this.aoConcluir = aoConcluir;
        this.obraEmEdicao = null;

        lblTitulo.setText("Nova obra");

        txtNome.clear();
        txtDescricao.clear();
        txtAno.clear();

        comboNivel.setValue(null);
        comboAutor.setValue(null);
        comboEstilo.setValue(null);
        comboTecnica.setValue(null);

        caminhoImagem = null;
        mostrarImagem();
    }


    // Preparar tela para editar uma obra
    public void prepararEdicao(Obra obra, Runnable aoConcluir) {

        this.aoConcluir = aoConcluir;
        this.obraEmEdicao = obra;

        lblTitulo.setText("Editar obra");

        txtNome.setText(obra.getNome());
        txtDescricao.setText(obra.getDescricao());
        txtAno.setText(obra.getAno());

        comboNivel.setValue(obra.getDificuldade());

        // Selecionar autor
        for (Autor autor : comboAutor.getItems()) {
            if (autor.getIdAutor() == obra.getIdAutor()) {
                comboAutor.setValue(autor);
                break;
            }
        }

        // Selecionar estilo
        for (Estilo estilo : comboEstilo.getItems()) {
            if (estilo.getIdEstilo() == obra.getIdEstilo()) {
                comboEstilo.setValue(estilo);
                break;
            }
        }

        // Selecionar técnica
        for (Tecnica tecnica : comboTecnica.getItems()) {
            if (tecnica.getIdTecnica() == obra.getIdTecnica()) {
                comboTecnica.setValue(tecnica);
                break;
            }
        }

        // Carregar imagem da obra
        caminhoImagem = obra.getImagem();
        mostrarImagem();
    }


    // Exibir imagem selecionada ou imagem padrão
    private void mostrarImagem() {

        Image imagem = caminhoImagem == null
                ? null
                : SeletorImagem.carregar(caminhoImagem);

        imgObra.setImage(imagem != null ? imagem : imagemPadrao);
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


    // Salvar ou editar obra
    private void aoSalvar() {

        if (txtNome.getText() == null || txtNome.getText().isBlank()) {
            avisar("O nome é obrigatório.");
            txtNome.requestFocus();
            return;
        }

        String dificuldade = comboNivel.getValue();

        Integer idAutor = comboAutor.getValue() == null
                ? null
                : comboAutor.getValue().getIdAutor();

        Integer idEstilo = comboEstilo.getValue() == null
                ? null
                : comboEstilo.getValue().getIdEstilo();

        Integer idTecnica = comboTecnica.getValue() == null
                ? null
                : comboTecnica.getValue().getIdTecnica();

        String nome = txtNome.getText().trim();

        // O DAO recebe uma lista, mas aqui trabalhamos com apenas uma imagem
        List<String> imagens = caminhoImagem == null
                ? List.of()
                : List.of(caminhoImagem);

        boolean ok;

        if (obraEmEdicao == null) {

            ok = obraDAO.criar(
                    nome,
                    txtDescricao.getText(),
                    txtAno.getText(),
                    dificuldade,
                    idAutor,
                    idTecnica,
                    idEstilo,
                    imagens
            );

        } else {

            ok = obraDAO.editar(
                    obraEmEdicao.getIdObra(),
                    nome,
                    txtDescricao.getText(),
                    txtAno.getText(),
                    dificuldade,
                    idAutor,
                    idTecnica,
                    idEstilo,
                    imagens
            );
        }

        if (ok) {
            if (aoConcluir != null) {
                aoConcluir.run();
            }
        } else {
            avisar("Erro ao salvar. Tente novamente.");
        }
    }


    // Cancelar
    private void aoCancelar() {
        if (aoConcluir != null) {
            aoConcluir.run();
        }
    }


    // Exibir mensagem de erro
    private void avisar(String mensagem) {

        if (lblErro != null) {
            lblErro.setText(mensagem);
        } else {
            new Alert(Alert.AlertType.WARNING, mensagem).show();
        }
    }
}
