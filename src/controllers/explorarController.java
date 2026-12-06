package controllers;

import dao.AutorDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import model.Autor;
import util.*;
import java.util.List;
import java.util.ArrayList;

public class explorarController {
    @FXML private Pane quadroAutor, quadroAutor2, quadroAutor3, quadroAutor4, quadroAutor5, quadroAutor6;
    @FXML private Pane caixa, caixa2, caixa3, caixa4, caixa5, caixa6;              // plaquinhas dos nomes
    @FXML private ImageView fotoAutor, fotoAutor2, fotoAutor3, fotoAutor4, fotoAutor5, fotoAutor6;
    @FXML private Label nomeAutor, nomeAutor2, nomeAutor3, nomeAutor4, nomeAutor5, nomeAutor6;
    @FXML private Button botaoAnterior, botaoProximo, addAutor, editAutor, excluirAutor, escolherTipo;
    @FXML private TextField barraPesquisa;

    private final AutorDAO autorDAO = new AutorDAO();
    private SelecaoDestacada selecao;

    @FXML
    public void initialize() {
        selecao = new SelecaoDestacada(
                new Pane[]{quadroAutor, quadroAutor2, quadroAutor3, quadroAutor4, quadroAutor5, quadroAutor6},
                new ImageView[]{fotoAutor, fotoAutor2, fotoAutor3, fotoAutor4, fotoAutor5, fotoAutor6},
                new Label[]{nomeAutor, nomeAutor2, nomeAutor3, nomeAutor4, nomeAutor5, nomeAutor6});
        selecao.adicionarPlacas(new Pane[]{caixa, caixa2, caixa3, caixa4, caixa5, caixa6});
        selecao.setAoAbrir(item -> abrirAutor((Autor) item));
        selecao.ligarBotoesPagina(botaoAnterior, botaoProximo);
        selecao.ligarPesquisa(barraPesquisa);

        if (addAutor != null) addAutor.setOnAction(e -> abrirFormulario(null));
        if (editAutor != null) editAutor.setOnAction(e -> aoEditar());
        if (excluirAutor != null) excluirAutor.setOnAction(e -> aoExcluir());
        MenuTipoExplorar.ligar(escolherTipo, Navegacao.TELA_AUTORES);

        recarregar();
    }

    // mantido por compatibilidade com quem ainda chama; a seleção agora fica na SelecaoDestacada
    public void setAutor(Autor autor) { }

    private void recarregar() {
        selecao.setItens(autorDAO.listarAutores());
    }

    // duplo clique: abre o autor; o voltar de lá devolve esta lista
    private void abrirAutor(Autor autor) {
        Scene cena = selecao.getScene();
        Parent telaLista = cena.getRoot();
        Runnable voltar = () -> { cena.setRoot(telaLista); recarregar(); };
        trocaTela.<autorController>trocarTela(cena, "/telasFXML/telaAutor.fxml",
                ctrl -> ctrl.prepararTela(autor, voltar));
    }

    // null = criar
    private void abrirFormulario(Autor autor) {
        Scene cena = selecao.getScene();
        Parent telaLista = cena.getRoot();
        Runnable concluir = () -> { cena.setRoot(telaLista); recarregar(); };
        trocaTela.<criarAutor>trocarTela(cena, "/telasFXML/criar+editarAutor.fxml", ctrl -> {
            if (autor == null) ctrl.prepararCriacao(concluir);
            else ctrl.prepararEdicao(autor, concluir);
        });
    }

    private void aoEditar() {
        Autor selecionado = (Autor) selecao.getSelecionado();
        if (selecionado == null) { avisarSelecao(); return; }
        Autor completo = autorDAO.buscarPorId(selecionado.getIdAutor());
        abrirFormulario(completo != null ? completo : selecionado);
    }

    private void aoExcluir() {
        Autor selecionado = (Autor) selecao.getSelecionado();
        if (selecionado == null) { avisarSelecao(); return; }

        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Confirmar exclusão");
        confirmacao.setHeaderText("Excluir autor");
        confirmacao.setContentText("Deseja realmente excluir \"" + selecionado.getNome() + "\"?");
        confirmacao.showAndWait().ifPresent(resposta -> {
            if (resposta == ButtonType.OK) {
                if (autorDAO.deletar(selecionado.getIdAutor())) recarregar();
                else new Alert(Alert.AlertType.ERROR, "Não foi possível excluir o autor.").show();
            }
        });
    }

    private void avisarSelecao() {
        new Alert(Alert.AlertType.INFORMATION, "Clique em um autor para selecioná-lo primeiro.").show();
    }

    @FXML private void paginaAnterior() { selecao.anterior(); }
    @FXML private void proximaPagina() { selecao.proxima(); }

    // tela geral: voltar leva para a tela inicial
    @FXML
    private void voltarTelaInicial(ActionEvent event) {
        Navegacao.voltarParaInicio((Node) event.getSource());
    }
}