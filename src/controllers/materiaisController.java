package controllers;

import dao.MaterialDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Window;
import model.Material;
import model.Tecnica;
import util.SeletorImagem;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class materiaisController {
    private static final int POR_PAGINA = 6;
    private static final String BORDA_SELECIONADO =
            "-fx-border-color: #CA5617; -fx-border-width: 3px; -fx-border-radius: 10px;";

    // os 6 cartões desenhados no FXML (telaMateriais.fxml)
    @FXML private Pane quadroMaterial, quadroMaterial2, quadroMaterial3, quadroMaterial4, quadroMaterial5, quadroMaterial6;
    @FXML private ImageView imgMaterial, imgMaterial2, imgMaterial3, imgMaterial4, imgMaterial5, imgMaterial6;
    @FXML private Label nomeMaterial, nomeMaterial2, nomeMaterial3, nomeMaterial4, nomeMaterial5, nomeMaterial6;
    @FXML private Button botaoAnterior, botaoProximo, addMaterial, editMaterial, excluirMaterial;

    private static final DropShadow BRILHO = new DropShadow(20, Color.web("#CA5617"));
    private final MaterialDAO materialDAO = new MaterialDAO();
    private List<Material> materiais = new ArrayList<>();
    private Material materialSelecionado;
    private int paginaAtual = 0;
    private int ultimoIndice = -1;
    private long ultimoClique = 0;

    private Pane[] quadros;
    private ImageView[] imagens;
    private Label[] nomes;
    private String[] estiloBase;

    @FXML
    public void initialize() {
        quadros = new Pane[]{quadroMaterial, quadroMaterial2, quadroMaterial3, quadroMaterial4, quadroMaterial5, quadroMaterial6};
        imagens = new ImageView[]{imgMaterial, imgMaterial2, imgMaterial3, imgMaterial4, imgMaterial5, imgMaterial6};
        nomes = new Label[]{nomeMaterial, nomeMaterial2, nomeMaterial3, nomeMaterial4, nomeMaterial5, nomeMaterial6};
        estiloBase = new String[POR_PAGINA];

        for (int i = 0; i < POR_PAGINA; i++) {
            final int posicao = i;
            estiloBase[i] = quadros[i].getStyle();
            quadros[i].setCursor(Cursor.HAND);
            quadros[i].setPickOnBounds(true);
            // filtro: recebe o clique mesmo que um botão ou imagem por cima o consuma
            quadros[i].addEventFilter(MouseEvent.MOUSE_CLICKED, e -> aoClicarMaterial(e, posicao));
        }

        addMaterial.setOnAction(e -> abrirEdicaoCriacao(null));
        editMaterial.setOnAction(e -> aoEditar());
        excluirMaterial.setOnAction(e -> aoExcluir());

        carregarMateriais();
    }

    private void carregarMateriais() {
        materiais = materialDAO.listarTodas();
        paginaAtual = 0;
        mostrarPagina();
    }

    // borda + brilho no cartão selecionado; a borda soma ao estilo que o cartão já tinha no FXML
    private void aplicarDestaque(int i, boolean selecionado) {
        quadros[i].setStyle(estiloBase[i] == null ? "" : estiloBase[i]);   // sem borda
        quadros[i].setEffect(selecionado ? BRILHO : null);                 // só o brilho
    }

    private void mostrarPagina() {
        int inicio = paginaAtual * POR_PAGINA;

        for (int i = 0; i < POR_PAGINA; i++) {
            int indice = inicio + i;
            if (indice < materiais.size()) {
                Material m = materiais.get(indice);
                nomes[i].setText(m.getNome());
                imagens[i].setImage(SeletorImagem.carregar(m.getImagem()));   // null = sem figura
                quadros[i].setVisible(true);

                boolean selecionada = materialSelecionado != null
                        && materialSelecionado.getIdMaterial() == m.getIdMaterial();
                aplicarDestaque(i, selecionada);
            } else {
                quadros[i].setVisible(false);
            }
        }
        botaoAnterior.setDisable(paginaAtual == 0);
        botaoProximo.setDisable((paginaAtual + 1) * POR_PAGINA >= materiais.size());
    }

    private void aoClicarMaterial(MouseEvent e, int posicao) {
        if (e.getButton() != MouseButton.PRIMARY) return;

        int indice = paginaAtual * POR_PAGINA + posicao;
        if (indice >= materiais.size()) return;

        long agora = System.currentTimeMillis();
        if (indice == ultimoIndice && agora - ultimoClique < 30) return;   // mesmo clique chegando duas vezes

        boolean duplo = e.getClickCount() >= 2 || (indice == ultimoIndice && agora - ultimoClique < 450);
        ultimoIndice = indice;
        ultimoClique = agora;

        Material m = materiais.get(indice);
        materialSelecionado = m;

        if (duplo) {
            ultimoIndice = -1;
            abrirMaterial(m);          // tela de detalhes
        } else {
            mostrarPagina();           // só seleciona e destaca
        }
    }

    private void abrirMaterial(Material material) {
        try {
            Scene cena = addMaterial.getScene();
            Parent telaAnterior = cena.getRoot();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaMaterial.fxml"));
            Parent tela = loader.load();
            materialController controller = loader.getController();
            controller.prepararTela(material, () -> {
                cena.setRoot(telaAnterior);
                materialSelecionado = null;
                carregarMateriais();
            });
            cena.setRoot(tela);
        } catch (IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Não foi possível abrir os detalhes do material.").showAndWait();
        }
    }

    private void aoEditar() {
        if (materialSelecionado == null) {
            new Alert(Alert.AlertType.WARNING, "Selecione um material para editar.").showAndWait();
            return;
        }
        abrirEdicaoCriacao(materialSelecionado);
    }

    // null = criar
    private void abrirEdicaoCriacao(Material material) {
        try {
            Scene cena = addMaterial.getScene();
            Parent telaAnterior = cena.getRoot();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/criar+editarMaterial.fxml"));
            Parent tela = loader.load();
            criarMaterial controller = loader.getController();
            Runnable aoConcluir = () -> {
                cena.setRoot(telaAnterior);
                materialSelecionado = null;
                carregarMateriais();
            };
            if (material == null) controller.prepararCriacao(aoConcluir);
            else controller.prepararEdicao(material, aoConcluir);
            cena.setRoot(tela);
        } catch (IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Não foi possível abrir o formulário de material.").showAndWait();
        }
    }

    private void aoExcluir() {
        if (materialSelecionado == null) {
            new Alert(Alert.AlertType.WARNING, "Selecione um material para excluir.").showAndWait();
            return;
        }
        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Excluir material");
        confirmacao.setHeaderText("Deseja realmente excluir este material?");
        confirmacao.setContentText(materialSelecionado.getNome());

        confirmacao.showAndWait().ifPresent(resposta -> {
            if (resposta == ButtonType.OK) {
                if (materialDAO.deletar(materialSelecionado.getIdMaterial())) {
                    materialSelecionado = null;
                    carregarMateriais();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Não foi possível excluir o material.").showAndWait();
                }
            }
        });
    }

    @FXML
    private void paginaAnterior() {
        if (paginaAtual > 0) {
            paginaAtual--;
            materialSelecionado = null;
            mostrarPagina();
        }
    }

    @FXML
    private void proximaPagina() {
        if ((paginaAtual + 1) * POR_PAGINA < materiais.size()) {
            paginaAtual++;
            materialSelecionado = null;
            mostrarPagina();
        }
    }

    @FXML
    private void voltarTelaInicial() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaInicial.fxml"));
            Parent tela = loader.load();
            addMaterial.getScene().setRoot(tela);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}