package controllers;

import dao.LeituraDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import model.Leitura;

public class criarLeitura {
    @FXML private TextField tituloTexto;
    @FXML private TextArea textoMateria;
    @FXML private Button btnSalvar, btnCancelar;

    private final LeituraDAO leituraDAO = new LeituraDAO();
    private int idLeitura;
    private Runnable aoConcluir;

    @FXML
    public void initialize() {
        textoMateria.setWrapText(true);
        btnSalvar.setOnAction(e -> aoSalvar());
        btnCancelar.setOnAction(e -> aoCancelar());
    }

    public void prepararEdicao(int id, Leitura leitura, Runnable aoConcluir) {
        this.aoConcluir = aoConcluir;
        this.idLeitura = id;
        if (leitura != null) {
            tituloTexto.setText(leitura.getTitulo());
            textoMateria.setText(leitura.getTexto());
        }
    }

    private void aoSalvar() {
        if (tituloTexto.getText() == null || tituloTexto.getText().isBlank()) {
            avisar("O título é obrigatório.");
            tituloTexto.requestFocus();
            return;
        }
        Leitura leitura = new Leitura(idLeitura, tituloTexto.getText().trim(), textoMateria.getText());

        if (leituraDAO.editar(leitura)) {
            if (aoConcluir != null) aoConcluir.run();
        } else {
            avisar("Erro ao salvar. Tente novamente.");
        }
    }

    private void aoCancelar() {
        if (aoConcluir != null) aoConcluir.run();
    }

    private void avisar(String mensagem) {
        new Alert(Alert.AlertType.WARNING, mensagem).show();
    }
}