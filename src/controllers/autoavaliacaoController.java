package controllers;

import dao.AvaliacaoDAO;
import dao.ObraDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import model.Obra;
import dao.sessaoUsuario;
import util.SeletorImagem;

import java.util.List;

public class autoavaliacaoController {

    @FXML private ImageView imgObra;
    @FXML private Label nomeObra, lblContador;
    @FXML private Button btnIniciante, btnIntermediario, btnAvancado;

    private final ObraDAO obraDAO = new ObraDAO();
    private final AvaliacaoDAO avaliacaoDAO = new AvaliacaoDAO();

    private List<Obra> obras;
    private int posicao = 0;
    private Runnable aoConcluir;   // vai para o menu inicial

    @FXML
    public void initialize() {
        btnIniciante.setOnAction(e -> aoAvaliar("INICIANTE"));
        btnIntermediario.setOnAction(e -> aoAvaliar("INTERMEDIARIO"));
        btnAvancado.setOnAction(e -> aoAvaliar("AVANÇADO"));
    }

    public void prepararAvaliacao(Runnable aoConcluir) {
        this.aoConcluir = aoConcluir;
        obras = obraDAO.listarTodas();
        posicao = 0;

        if (obras.isEmpty()) {          // sem obras cadastradas, pula a tela
            if (aoConcluir != null) aoConcluir.run();
            return;
        }
        mostrarObra();
    }

    private void mostrarObra() {
        Obra obra = obras.get(posicao);
        nomeObra.setText(obra.getNome());
        //lblAutor.setText(obra.getNomeAutor());
        lblContador.setText((posicao + 1) + " de " + obras.size());
        imgObra.setImage(SeletorImagem.carregar(obra.getImagem()));
    }

    private void aoAvaliar(String nivel) {
        Obra obra = obras.get(posicao);
        int idUsuario = sessaoUsuario.getUsuarioAtual().getIdUsuario();
        boolean ok = avaliacaoDAO.salvar(idUsuario, obra.getIdObra(), nivel);

        if (!ok) {
            new Alert(Alert.AlertType.WARNING, "Erro ao salvar avaliação. Tente novamente.").show();
            return;
        }

        posicao++;
        if (posicao >= obras.size()) {   // acabaram os cards
            if (aoConcluir != null) aoConcluir.run();
        } else {
            mostrarObra();
        }
    }
}