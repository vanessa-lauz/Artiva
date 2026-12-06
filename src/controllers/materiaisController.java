package controllers;

import dao.MaterialDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import model.Material;
import util.MenuTipoExplorar;
import util.Navegacao;
import util.SelecaoDestacada;
import util.trocaTela;

import java.io.IOException;

public class materiaisController {
    @FXML private Pane quadroMaterial, quadroMaterial2, quadroMaterial3, quadroMaterial4, quadroMaterial5, quadroMaterial6;
    @FXML private ImageView imgMaterial, imgMaterial2, imgMaterial3, imgMaterial4, imgMaterial5, imgMaterial6;
    @FXML private Label nomeMaterial, nomeMaterial2, nomeMaterial3, nomeMaterial4, nomeMaterial5, nomeMaterial6;
    @FXML private Button botaoAnterior, botaoProximo, addMaterial, editMaterial, excluirMaterial, escolherTipo;
    @FXML private TextField barraPesquisa;

    private final MaterialDAO materialDAO = new MaterialDAO();
    private SelecaoDestacada selecao;

    @FXML
    public void initialize() {
        selecao = new SelecaoDestacada(
                new Pane[]{quadroMaterial, quadroMaterial2, quadroMaterial3, quadroMaterial4, quadroMaterial5, quadroMaterial6},
                new ImageView[]{imgMaterial, imgMaterial2, imgMaterial3, imgMaterial4, imgMaterial5, imgMaterial6},
                new Label[]{nomeMaterial, nomeMaterial2, nomeMaterial3, nomeMaterial4, nomeMaterial5, nomeMaterial6});
        selecao.setAoAbrir(item -> abrirMaterial((Material) item));
        selecao.ligarBotoesPagina(botaoAnterior, botaoProximo);
        selecao.ligarPesquisa(barraPesquisa);

        if (addMaterial != null) addMaterial.setOnAction(e -> abrirFormulario(null));
        if (editMaterial != null) editMaterial.setOnAction(e -> aoEditar());
        if (excluirMaterial != null) excluirMaterial.setOnAction(e -> aoExcluir());
        MenuTipoExplorar.ligar(escolherTipo, Navegacao.TELA_MATERIAIS);

        recarregar();
    }

    private void recarregar() {
        selecao.setItens(materialDAO.listarTodas());
    }

    // duplo clique: abre os detalhes; o voltar de lá devolve esta lista
    private void abrirMaterial(Material material) {
        Scene cena = selecao.getScene();
        Parent telaLista = cena.getRoot();
        Runnable voltar = () -> { cena.setRoot(telaLista); recarregar(); };
        trocaTela.<materialController>trocarTela(cena, "/telasFXML/telaMaterial.fxml",
                ctrl -> ctrl.prepararTela(material, voltar));
    }

    // null = criar
    private void abrirFormulario(Material material) {
        Scene cena = selecao.getScene();
        Parent telaLista = cena.getRoot();
        Runnable concluir = () -> { cena.setRoot(telaLista); recarregar(); };
        trocaTela.<criarMaterial>trocarTela(cena, "/telasFXML/criar+editarMaterial.fxml", ctrl -> {
            if (material == null) ctrl.prepararCriacao(concluir);
            else ctrl.prepararEdicao(material, concluir);
        });
    }

    private void aoEditar() {
        Material m = (Material) selecao.getSelecionado();
        if (m == null) { avisarSelecao(); return; }
        abrirFormulario(m);
    }

    private void aoExcluir() {
        Material m = (Material) selecao.getSelecionado();
        if (m == null) { avisarSelecao(); return; }

        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Excluir material");
        confirmacao.setHeaderText("Deseja realmente excluir este material?");
        confirmacao.setContentText(m.getNome());
        confirmacao.showAndWait().ifPresent(resposta -> {
            if (resposta == ButtonType.OK) {
                if (materialDAO.deletar(m.getIdMaterial())) recarregar();
                else new Alert(Alert.AlertType.ERROR, "Não foi possível excluir o material.").showAndWait();
            }
        });
    }

    private void avisarSelecao() {
        new Alert(Alert.AlertType.INFORMATION, "Clique em um material para selecioná-lo primeiro.").show();
    }

    @FXML private void paginaAnterior() { selecao.anterior(); }
    @FXML private void proximaPagina() { selecao.proxima(); }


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