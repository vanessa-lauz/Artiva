package controllers;
import dao.MaterialDAO;
import dao.ObraDAO;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;
import model.Material;
import model.Obra;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import model.Tecnica;
import util.SeletorImagem;
import dao.TecnicaDAO;
import util.trocaTela;

import java.io.InputStream;
import java.util.List;

public class tecnicaController {

    @FXML private ImageView imgTecnica, imgObra, imgObra2, imgObra3, imgObra4, imgObra5;
    @FXML private Text txtNome, txtDescricao;
    @FXML private HBox caixaObras;
    @FXML private Button obrasAnterior, obrasProximo, botaoObra, botaoObra2, botaoObra3, botaoObra4, botaoObra5, editTecnica, excluirTecnica;
    @FXML private Label nomeObra, nomeObra2, nomeObra3, nomeObra4, nomeObra5;
    private final TecnicaDAO tecnicaDAO = new TecnicaDAO();
    private Tecnica tecnicaAtual;
    private final ObraDAO obraDAO = new ObraDAO();
    private Runnable aoVoltar;
    private Image imagemPadrao;
    private List<Obra> obrasCarregadas;
    private int inicioObras = 0;
    private final int OBRAS_POR_PAGINA = 4;
    @FXML
    public void initialize() {
        InputStream is = getClass().getResourceAsStream(
                "/resources/images/avatarBranco.png"
        );
        if (is != null) {
            imagemPadrao = new Image(is);
        }
        editTecnica.setOnAction(e -> editarTecnica());
        excluirTecnica.setOnAction(e -> excluirTecnica());
    }

    public void setTecnica(Tecnica tecnica) {
        // busca de novo no banco, para mostrar sempre os dados e a imagem atuais
        Tecnica tec = new TecnicaDAO().buscarPorId(tecnica.getIdTecnica());
        this.tecnicaAtual = (tec != null) ? tec :   tecnica;

        txtNome.setText(tecnicaAtual.getNome());
        preencherImagem(tecnicaAtual);
        //preencherObras(materialAtual);
        //colocarMoldura();
        txtDescricao.setText(tecnicaAtual.getDescricao() == null ? "" : tecnicaAtual.getDescricao());
    }

    public void prepararTela(Tecnica tecnica, Runnable aoVoltar) {

        this.tecnicaAtual = tecnica;
        this.aoVoltar = aoVoltar;

        txtNome.setText(tecnica.getNome());

        txtDescricao.setText(
                tecnica.getDescricao() == null ? "" : tecnica.getDescricao()
        );

        Image imagem = SeletorImagem.carregar(tecnica.getImagem());

        imgTecnica.setImage(imagem != null ? imagem : imagemPadrao);

        carregarObras(tecnica.getIdTecnica());
    }

    private void preencherImagem(Tecnica tecnica) {
        Image img = SeletorImagem.carregar(tecnica.getImagem());
        if (img == null && tecnica.getImagem() != null && !tecnica.getImagem().isBlank()) {
            System.out.println("Imagem não encontrada para a tecnica: " + tecnica.getNome());
        }
        imgTecnica.setImage(img);                        // null = sem imagem, mas a tela não quebra
    }

    private void carregarObras(int idTecnica) {
        obrasCarregadas = obraDAO.listarPorTecnica(idTecnica);
        inicioObras = 0;
        exibirObras();
    }

    private void exibirObras() {

        Label[] labels = {
                nomeObra, nomeObra2, nomeObra3, nomeObra4, nomeObra5
        };

        ImageView[] imagens = {
                imgObra, imgObra2, imgObra3, imgObra4, imgObra5
        };

        Button[] botoes = {
                botaoObra, botaoObra2, botaoObra3, botaoObra4, botaoObra5
        };

        for (ImageView imagem : imagens) {
            imagem.setFitWidth(180);
            imagem.setFitHeight(140);
            imagem.setPreserveRatio(true);
        }

        // Limpar os cards
        for (int i = 0; i < labels.length; i++) {
            labels[i].setText("");
            labels[i].setVisible(false);
            labels[i].setManaged(false);

            imagens[i].setImage(null);
            imagens[i].setVisible(false);
            imagens[i].setManaged(false);

            botoes[i].setVisible(false);
            botoes[i].setManaged(false);
        }

        if (obrasCarregadas == null || obrasCarregadas.isEmpty()) {
            obrasAnterior.setDisable(true);
            obrasProximo.setDisable(true);
            return;
        }

        int fim = Math.min(
                inicioObras + OBRAS_POR_PAGINA,
                obrasCarregadas.size()
        );

        for (int i = inicioObras; i < fim; i++) {

            Obra obra = obrasCarregadas.get(i);
            int indice = i - inicioObras;

            // Nome
            labels[indice].setText(obra.getNome());
            labels[indice].setVisible(true);
            labels[indice].setManaged(true);

            // Imagem
            Image imagem = SeletorImagem.carregar(obra.getImagem());

            imagens[indice].setImage(imagem);
            imagens[indice].setVisible(true);
            imagens[indice].setManaged(true);

            // Botão
            botoes[indice].setVisible(true);
            botoes[indice].setManaged(true);
            botoes[indice].setOnAction(event -> abrirObra(obra));
        }

        obrasAnterior.setDisable(inicioObras == 0);
        obrasProximo.setDisable(fim >= obrasCarregadas.size());
    }

    // obra da técnica: o voltar da obra devolve para esta técnica
    private void abrirObra(Obra obra) {
        Scene cena = botaoObra.getScene();
        Parent telaTecnica = cena.getRoot();
        Runnable voltar = () -> cena.setRoot(telaTecnica);
        trocaTela.<obraController>trocarTela(cena, "/telasFXML/telaObra.fxml",
                ctrl -> ctrl.prepararTela(obra, voltar));
    }

    private void editarTecnica() {
        Scene cena = editTecnica.getScene();
        Parent telaDetalhe = cena.getRoot();
        int idTecnica = tecnicaAtual.getIdTecnica();
        Runnable concluir = () -> {
            cena.setRoot(telaDetalhe);
            Tecnica atualizada = tecnicaDAO.buscarPorId(idTecnica);
            if (atualizada != null) prepararTela(atualizada, aoVoltar);    // atualiza esta mesma tela
        };
        trocaTela.<criarTecnica>trocarTela(cena, "/telasFXML/criar+editarTecnica.fxml",
                ctrl -> ctrl.prepararEdicao(tecnicaAtual, concluir));
    }

    private void excluirTecnica() {

        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);

        confirmacao.setTitle("Excluir técnica");
        confirmacao.setHeaderText("Deseja realmente excluir esta técnica?");
        confirmacao.setContentText(
                "A técnica \"" + tecnicaAtual.getNome() +
                        "\" será excluída permanentemente."
        );

        ButtonType sim = new ButtonType("Excluir");
        ButtonType nao = new ButtonType("Cancelar");

        confirmacao.getButtonTypes().setAll(sim, nao);

        confirmacao.showAndWait().ifPresent(resposta -> {

            if (resposta == sim) {

                boolean excluiu = tecnicaDAO.deletar(
                        tecnicaAtual.getIdTecnica()
                );

                if (excluiu) {

                    if (aoVoltar != null) {
                        aoVoltar.run();
                    }

                } else {

                    Alert erro = new Alert(Alert.AlertType.ERROR);
                    erro.setTitle("Erro");
                    erro.setHeaderText("Não foi possível excluir a técnica.");
                    erro.setContentText(
                            "Verifique se existem obras vinculadas a essa técnica."
                    );
                    erro.showAndWait();
                }
            }
        });
    }

    private void abrirTelaTecnica(Stage stage, Tecnica tecnica) {

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/telasFXML/telaTecnica.fxml")
            );

            Scene scene = new Scene(loader.load());

            tecnicaController controller = loader.getController();

            controller.prepararTela(tecnica, aoVoltar);

            stage.setScene(scene);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @FXML
    private void obrasAnterior() {
        inicioObras = Math.max(0, inicioObras - OBRAS_POR_PAGINA);
        exibirObras();
    }

    @FXML
    private void obrasProximo() {
        if (inicioObras + OBRAS_POR_PAGINA < obrasCarregadas.size()) {
            inicioObras += OBRAS_POR_PAGINA;
            exibirObras();
        }
    }


    @FXML
    private void voltarTelaInicial(ActionEvent event) {
        if (aoVoltar != null) {
            aoVoltar.run();
        }
    }
}
