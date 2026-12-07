package controllers;

import dao.ObraDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import model.Obra;
import util.MenuTipoExplorar;
import util.Navegacao;
import util.SelecaoDestacada;
import util.trocaTela;
import dao.sessaoUsuario;
import dao.AvaliacaoDAO;
import javafx.geometry.Side;
import java.util.List;
import java.util.ArrayList;

public class obrasController {
    @FXML private Pane quadroObra, quadroObra2, quadroObra3, quadroObra4, quadroObra5, quadroObra6;
    @FXML private Pane caixa, caixa2, caixa3, caixa4, caixa5, caixa6;               // plaquinhas dos nomes
    @FXML private ImageView imgObra, imgObra2, imgObra3, imgObra4, imgObra5, imgObra6;
    @FXML private Label nomeObra, nomeObra2, nomeObra3, nomeObra4, nomeObra5, nomeObra6;
    @FXML private Button botaoAnterior, botaoProximo, addObra, editObra, excluirObra, escolherTipo;
    @FXML private MenuButton escolherNivel;
    @FXML private void todos()         { trocarNivel(null); }
    @FXML private void iniciante()     { trocarNivel("INICIANTE"); }
    @FXML private void intermediario() { trocarNivel("INTERMEDIARIO"); }
    @FXML private void avancado()      { trocarNivel("AVANÇADO"); }

    private final AvaliacaoDAO avaliacaoDAO = new AvaliacaoDAO();
    private String nivelAtual = null;   // null = todos os níveis
    private final ObraDAO obraDAO = new ObraDAO();
    private SelecaoDestacada selecao;

    @FXML
    public void initialize() {
        selecao = new SelecaoDestacada(
                new Pane[]{quadroObra, quadroObra2, quadroObra3, quadroObra4, quadroObra5, quadroObra6},
                new ImageView[]{imgObra, imgObra2, imgObra3, imgObra4, imgObra5, imgObra6},
                new Label[]{nomeObra, nomeObra2, nomeObra3, nomeObra4, nomeObra5, nomeObra6});
        selecao.setAoAbrir(item -> abrirObra((Obra) item));
        selecao.adicionarPlacas(new Pane[]{caixa, caixa2, caixa3, caixa4, caixa5, caixa6});
        selecao.ligarBotoesPagina(botaoAnterior, botaoProximo);

        if (addObra != null) addObra.setOnAction(e -> abrirFormulario(null));
        if (editObra != null) editObra.setOnAction(e -> aoEditar());
        if (excluirObra != null) excluirObra.setOnAction(e -> aoExcluir());
        MenuTipoExplorar.ligar(escolherTipo, Navegacao.TELA_OBRAS);
        recarregar();
    }

    private void recarregar() {
        List<Obra> todas = obraDAO.listarTodas();

        if (nivelAtual == null || !sessaoUsuario.temUsuarioLogado()) {
            selecao.setItens(todas);
            return;
        }

        int idUsuario = sessaoUsuario.getUsuarioAtual().getIdUsuario();
        List<Integer> ids = avaliacaoDAO.listarIdsPorNivel(idUsuario, nivelAtual);

        List<Obra> filtradas = new ArrayList<>();
        for (Obra o : todas) {
            if (ids.contains(o.getIdObra())) {
                filtradas.add(o);
            }
        }
        selecao.setItens(filtradas);
    }

    private void trocarNivel(String nivel) {
        nivelAtual = nivel;
        recarregar();
    }

    // duplo clique: abre a obra; o voltar de lá devolve esta mesma lista (recarregada)
    private void abrirObra(Obra obra) {
        Scene cena = selecao.getScene();
        Parent telaLista = cena.getRoot();
        Runnable voltar = () -> { cena.setRoot(telaLista); recarregar(); };
        trocaTela.<obraController>trocarTela(cena, "/telasFXML/telaObra.fxml",
                ctrl -> ctrl.prepararTela(obra, voltar));
    }

    // null = criar
    private void abrirFormulario(Obra obra) {
        Scene cena = selecao.getScene();
        Parent telaLista = cena.getRoot();
        Runnable concluir = () -> { cena.setRoot(telaLista); recarregar(); };
        trocaTela.<criarObra>trocarTela(cena, "/telasFXML/criar+editarObras.fxml", ctrl -> {
            if (obra == null) ctrl.prepararCriacao(concluir);
            else ctrl.prepararEdicao(obra, concluir);
        });
    }

    private void aoEditar() {
        if (!(selecao.getSelecionado() instanceof Obra selecionada)) {
            avisarSelecao();
            return;
        }
        Obra completa = obraDAO.buscarObraID(selecionada.getIdObra());
        abrirFormulario(completa != null ? completa : selecionada);
    }

    private void aoExcluir() {
        if (!(selecao.getSelecionado() instanceof Obra selecionada)) {
            avisarSelecao();
            return;
        }

        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Confirmar exclusão");
        confirmacao.setHeaderText("Excluir obra");
        confirmacao.setContentText("Deseja realmente excluir \"" + selecionada.getNome() + "\"?");
        confirmacao.showAndWait().ifPresent(resposta -> {
            if (resposta == ButtonType.OK) {
                if (obraDAO.deletar(selecionada.getIdObra())) recarregar();
                else new Alert(Alert.AlertType.ERROR, "Não foi possível excluir a obra.").show();
            }
        });
    }

    private void avisarSelecao() {
        new Alert(Alert.AlertType.INFORMATION, "Clique em uma obra para selecioná-la primeiro.").show();
    }

    @FXML private void paginaAnterior() { selecao.anterior(); }
    @FXML private void proximaPagina() { selecao.proxima(); }

    // tela geral: voltar leva para a tela inicial
    @FXML
    private void voltarTelaInicial(ActionEvent event) {
        Navegacao.voltarParaInicio((Node) event.getSource());
    }
}