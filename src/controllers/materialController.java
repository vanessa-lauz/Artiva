package controllers;

import dao.MaterialDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import model.Material;
import util.Navegacao;
import util.SeletorImagem;
import util.trocaTela;

import java.io.IOException;

public class materialController {
    @FXML private Text txtMaterial, txtDescricao;
    @FXML private Label labelTipo;
    @FXML private ImageView imgMaterial;
    @FXML private Button editMaterial, excluirMaterial, btnVoltar;

    private Material materialAtual;
    private Runnable aoVoltar;

    @FXML
    public void initialize() {
        if (editMaterial != null) editMaterial.setOnAction(e -> editar());
        if (excluirMaterial != null) excluirMaterial.setOnAction(e -> excluir());
        if (btnVoltar != null) btnVoltar.setOnAction(e -> irParaTelaAnterior());
    }

    public void setMaterial(Material material) {
        // busca de novo no banco, para mostrar sempre os dados e a imagem atuais
        Material mat = new MaterialDAO().buscarPorId(material.getIdMaterial());
        this.materialAtual = (mat != null) ? mat :   material;

        txtMaterial.setText(materialAtual.getNome());
        if (labelTipo != null) {
            labelTipo.setText(materialAtual.getTipo() == null ? "" : materialAtual.getTipo().name());
        }
        preencherImagem(materialAtual);
        //preencherObras(materialAtual);
        //colocarMoldura();
        txtDescricao.setText(materialAtual.getDescricao() == null ? "" : materialAtual.getDescricao());
    }

    private void preencherImagem(Material material) {
        Image img = SeletorImagem.carregar(material.getImagem());
        if (img == null && material.getImagem() != null && !material.getImagem().isBlank()) {
            System.out.println("Imagem não encontrada para o estilo: " + material.getNome());
        }
        imgMaterial.setImage(img);                        // null = sem imagem, mas a tela não quebra
    }

    // aberto sem informar para onde voltar (tela inicial): o voltar leva à tela inicial
    public void prepararTela(Material material) {
        prepararTela(material, null);
    }

    // chamado pela lista; aoVoltar devolve para a lista já recarregada
    public void prepararTela(Material material, Runnable aoVoltar) {
        this.materialAtual = material;
        this.aoVoltar = aoVoltar;

        System.out.println("telaMaterial -> txtNome=" + txtMaterial + " | txtDescricao=" + txtDescricao
                + " | labelTipo=" + labelTipo + " | imgMaterial=" + imgMaterial);

        texto(txtMaterial, material.getNome());
        texto(txtDescricao, material.getDescricao() == null ? "" : material.getDescricao());
        if (material.getTipo() == null) {
            texto(labelTipo, "");
        } else {
            String t = material.getTipo().name();
            texto(labelTipo, t.charAt(0) + t.substring(1).toLowerCase());
        }
        if (imgMaterial != null) imgMaterial.setImage(SeletorImagem.carregar(material.getImagem()));
        System.out.println("id material:"+ materialAtual.getIdMaterial());
    }

    private void texto(Node no, String valor) {
        if (no == null) {
            System.out.println("AVISO: um campo de texto do telaMaterial.fxml está sem fx:id correspondente");
            return;
        }
        if (no instanceof Text t) t.setText(valor);
        else if (no instanceof Labeled l) l.setText(valor);
        else if (no instanceof TextInputControl c) c.setText(valor);
    }

    // abre o formulário; ao salvar ou cancelar volta para a lista (recarregada)
    private void editar() {
        if (materialAtual == null) return;
        try {
            Scene cena = txtMaterial.getScene();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/criar+editarMaterial.fxml"));
            Parent tela = loader.load();
            criarMaterial controller = loader.getController();
            controller.prepararEdicao(materialAtual, this::irParaTelaAnterior);
            cena.setRoot(tela);
        } catch (IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Não foi possível abrir o formulário de material.").showAndWait();
        }
    }

    private void excluir() {
        if (materialAtual == null) return;
        Alert conf = new Alert(Alert.AlertType.CONFIRMATION,
                "Excluir o material \"" + materialAtual.getNome() + "\"?", ButtonType.YES, ButtonType.NO);
        conf.showAndWait().filter(b -> b == ButtonType.YES).ifPresent(b -> {
            if (new MaterialDAO().deletar(materialAtual.getIdMaterial())) {
                irParaTelaAnterior();
            } else {
                new Alert(Alert.AlertType.ERROR, "Não foi possível excluir o material.").show();
            }
        });
    }

    private void irParaTelaAnterior() {
        if (aoVoltar != null) aoVoltar.run();
        else Navegacao.voltarParaInicio(txtMaterial);
    }
    @FXML
    private void voltarTela(ActionEvent event) {
        Scene cena = ((Node) event.getSource()).getScene();
        trocaTela.trocarTela(cena, "/telasFXML/telaExplorar.fxml", null);  // AJUSTE: lista desse tipo
    }
}