package controllers;

import dao.TecnicaDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import model.Tecnica;
import util.MenuTipoExplorar;
import util.Navegacao;
import util.SeletorImagem;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class tecnicasController {
    private static final int POR_PAGINA = 6;
    private static final String BORDA_SELECIONADO =
            "-fx-border-color: #CA5617; -fx-border-width: 3px; -fx-border-radius: 10px;";

    // os 6 cartões que você desenhou no FXML
    @FXML private Pane quadroTecnica, quadroTecnica2, quadroTecnica3, quadroTecnica4, quadroTecnica5, quadroTecnica6;
    @FXML private ImageView imgTecnica, imgTecnica2, imgTecnica3, imgTecnica4, imgTecnica5, imgTecnica6;
    @FXML private Label nomeTecnica, nomeTecnica2, nomeTecnica3, nomeTecnica4, nomeTecnica5, nomeTecnica6;
    @FXML private Button botaoAnterior, botaoProximo, addTecnica, editTecnica, excluirTecnica, escolherTipo;

    private final TecnicaDAO tecnicaDAO = new TecnicaDAO();
    private List<Tecnica> tecnicas = new ArrayList<>();
    private Tecnica tecnicaSelecionada;
    private int paginaAtual = 0;
    private static final DropShadow BRILHO = new DropShadow(20, Color.web("#CA5617"));
    private Pane[] quadros;
    private ImageView[] imagens;
    private Label[] nomes;
    private String[] estiloBase;        // o estilo que cada cartão já tinha no FXML

    @FXML
    public void initialize() {
        quadros = new Pane[]{quadroTecnica, quadroTecnica2, quadroTecnica3, quadroTecnica4, quadroTecnica5, quadroTecnica6};
        imagens = new ImageView[]{imgTecnica, imgTecnica2, imgTecnica3, imgTecnica4, imgTecnica5, imgTecnica6};
        nomes = new Label[]{nomeTecnica, nomeTecnica2, nomeTecnica3, nomeTecnica4, nomeTecnica5, nomeTecnica6};
        estiloBase = new String[POR_PAGINA];

        for (int i = 0; i < POR_PAGINA; i++) {
            final int posicao = i;
            estiloBase[i] = quadros[i].getStyle();
            quadros[i].setCursor(Cursor.HAND);
            quadros[i].setPickOnBounds(true);
            // filtro: recebe o clique mesmo que um botão ou imagem por cima o consuma
            quadros[i].addEventFilter(MouseEvent.MOUSE_CLICKED, e -> aoClicarTecnica(e, posicao));
        }
        addTecnica.setOnAction(e -> abrirFormulario(null));
        editTecnica.setOnAction(e -> aoEditar());
        excluirTecnica.setOnAction(e -> aoExcluir());
        MenuTipoExplorar.ligar(escolherTipo, Navegacao.TELA_MATERIAIS);

        carregarTecnicas();
    }

    private void carregarTecnicas() {
        tecnicas = tecnicaDAO.listarTodas();
        paginaAtual = 0;
        mostrarPagina();
    }

    // preenche os cartões do FXML; os que sobram ficam escondidos
    private void mostrarPagina() {
        int inicio = paginaAtual * POR_PAGINA;

        for (int i = 0; i < POR_PAGINA; i++) {
            int indice = inicio + i;
            if (indice < tecnicas.size()) {
                Tecnica t = tecnicas.get(indice);
                nomes[i].setText(t.getNome());
                imagens[i].setImage(SeletorImagem.carregar(t.getImagem()));
                quadros[i].setVisible(true);

                boolean selecionada = tecnicaSelecionada != null
                        && tecnicaSelecionada.getIdTecnica() == t.getIdTecnica();
                aplicarDestaque(i, selecionada);
            } else {
                quadros[i].setVisible(false);
            }
        }
        botaoAnterior.setDisable(paginaAtual == 0);
        botaoProximo.setDisable((paginaAtual + 1) * POR_PAGINA >= tecnicas.size());
    }

    // borda + brilho no cartão selecionado; a borda soma ao estilo que o cartão já tinha no FXML
    private void aplicarDestaque(int i, boolean selecionado) {
        String base = (estiloBase[i] == null) ? "" : estiloBase[i].trim();
        if (selecionado) {
            if (!base.isEmpty() && !base.endsWith(";")) base += ";";
            base += BORDA_SELECIONADO;
        }
        quadros[i].setStyle(base);
        quadros[i].setEffect(selecionado ? BRILHO : null);
    }

    // um clique seleciona, dois cliques abrem
    private void aoClicarTecnica(MouseEvent e, int posicao) {
        int indice = paginaAtual * POR_PAGINA + posicao;
        if (indice >= tecnicas.size() || e.getButton() != MouseButton.PRIMARY) return;

        Tecnica t = tecnicas.get(indice);
        tecnicaSelecionada = t;
        if (e.getClickCount() == 2) {
            abrirTecnica(t);
        } else {
            mostrarPagina();
        }
    }

    private void abrirTecnica(Tecnica tecnica) {
        try {
            Scene cena = addTecnica.getScene();
            Parent telaAnterior = cena.getRoot();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaTecnica.fxml"));
            Parent tela = loader.load();
            tecnicaController controller = loader.getController();
            controller.prepararTela(tecnica, () -> {
                cena.setRoot(telaAnterior);
                carregarTecnicas();
            });
            cena.setRoot(tela);
        } catch (IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Não foi possível abrir os detalhes da técnica.").showAndWait();
        }
    }

    private void aoEditar() {
        if (tecnicaSelecionada == null) {
            new Alert(Alert.AlertType.WARNING, "Selecione uma técnica para editar.").showAndWait();
            return;
        }
        abrirFormulario(tecnicaSelecionada);
    }

    // null = criar
    private void abrirFormulario(Tecnica tecnica) {
        try {
            Scene cena = addTecnica.getScene();
            Parent telaAnterior = cena.getRoot();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/criar+editarTecnica.fxml"));
            Parent tela = loader.load();
            criarTecnica controller = loader.getController();
            Runnable aoConcluir = () -> {
                cena.setRoot(telaAnterior);
                tecnicaSelecionada = null;
                carregarTecnicas();
            };
            if (tecnica == null) controller.prepararCriacao(aoConcluir);
            else controller.prepararEdicao(tecnica, aoConcluir);
            cena.setRoot(tela);
        } catch (IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Não foi possível abrir o formulário de técnica.").showAndWait();
        }
    }

    private void aoExcluir() {
        if (tecnicaSelecionada == null) {
            new Alert(Alert.AlertType.WARNING, "Selecione uma técnica para excluir.").showAndWait();
            return;
        }
        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Excluir técnica");
        confirmacao.setHeaderText("Deseja realmente excluir esta técnica?");
        confirmacao.setContentText(tecnicaSelecionada.getNome());

        confirmacao.showAndWait().ifPresent(resposta -> {
            if (resposta == ButtonType.OK) {
                if (tecnicaDAO.deletar(tecnicaSelecionada.getIdTecnica())) {
                    tecnicaSelecionada = null;
                    carregarTecnicas();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Não foi possível excluir a técnica.").showAndWait();
                }
            }
        });
    }

    @FXML
    private void paginaAnterior() {
        if (paginaAtual > 0) {
            paginaAtual--;
            tecnicaSelecionada = null;
            mostrarPagina();
        }
    }

    @FXML
    private void proximaPagina() {
        if ((paginaAtual + 1) * POR_PAGINA < tecnicas.size()) {
            paginaAtual++;
            tecnicaSelecionada = null;
            mostrarPagina();
        }
    }

    @FXML
    private void voltarTelaInicial() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaInicial.fxml"));
            Parent tela = loader.load();
            addTecnica.getScene().setRoot(tela);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}