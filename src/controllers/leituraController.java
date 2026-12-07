package controllers;

import dao.LeituraDAO;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import model.Leitura;
import util.trocaTela;

import java.awt.Desktop;
import java.net.URI;

public class leituraController {
    @FXML private Label tituloTexto;
    @FXML private TextArea textoMateria;

    private final String LINK_1 = "https://enciclopedia.itaucultural.org.br/termos/80008-impressionismo";
    private final String LINK_2 = "https://dasartes.com.br/colunas/alto-falante/monet-e-a-teoria-das-cores/";

    private final LeituraDAO leituraDAO = new LeituraDAO();
    private int idLeitura;
    private Leitura leitura;

    @FXML
    public void initialize() {
        textoMateria.setEditable(false);
        textoMateria.setWrapText(true);
    }

    public void prepararLeitura(int id, Leitura leitura) {
        this.idLeitura = id;
        this.leitura = leitura;
        if (leitura == null) {
            tituloTexto.setText("Sem leitura disponível");
            textoMateria.setText("");
        } else {
            tituloTexto.setText(leitura.getTitulo());
            textoMateria.setText(leitura.getTexto());
        }
    }

    public static void abrir(Scene cena, int idLeitura) {
        Leitura l = new LeituraDAO().buscarPorId(idLeitura); // pode ser null
        trocaTela.trocarTela(cena, "/telasFXML/telaLeitura.fxml",
                (leituraController c) -> c.prepararLeitura(idLeitura, l));
    }

    @FXML
    void lerIntegra() {
        if (leitura == null) {
            new Alert(Alert.AlertType.INFORMATION, "Sem leitura disponível.").show();
            return;
        }
        String link = (idLeitura == 1) ? LINK_1 : LINK_2;
        try {
            Desktop.getDesktop().browse(new URI(link));
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Não foi possível abrir o navegador.").show();
        }
    }

    @FXML
    void editarLeitura() {
        Scene cena = textoMateria.getScene();
        trocaTela.trocarTela(cena, "/telasFXML/criar+editarLeitura.fxml",
                (criarLeitura c) -> c.prepararEdicao(idLeitura, leitura,
                        () -> abrir(cena, idLeitura)));
    }

    @FXML
    void excluirLeitura() {
        if (leitura == null) return; // já está sem leitura

        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION,
                "Excluir esta leitura?", ButtonType.YES, ButtonType.NO);
        confirmacao.showAndWait();
        if (confirmacao.getResult() != ButtonType.YES) return;

        if (leituraDAO.excluir(idLeitura)) {
            prepararLeitura(idLeitura, null);
        } else {
            new Alert(Alert.AlertType.WARNING, "Erro ao excluir. Tente novamente.").show();
        }
    }

    @FXML
    void voltarTela() {
        trocaTela.trocarTela(textoMateria.getScene(), "/telasFXML/telaAprender.fxml", null);
    }
}