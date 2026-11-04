package controllers;

import dao.EstiloArtisticoDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class estiloController {
    @FXML
    private void voltarTelaInicial(ActionEvent event) {//getSource=pega o objeto q causou o evento(pintura destaque/botao)
        Stage stage=(Stage)((Node)event.getSource()).getScene().getWindow();//pega Scene onde ta o botao e janela
        try {//tenta fazer a troca de tela/carregar nova tela .fxml
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telasFXML/telaInicial.fxml"));
            Scene scene=new Scene(loader.load());//carrega o destaque1.fxml e cria uma scene com ele
            stage.setScene(scene);//troca pra tela nova. stage é a tela antiga
        } catch (Exception e) {//pega erro de exceção
            e.printStackTrace();
        }
    }
    @FXML
    private FlowPane containerEstilos;

    @FXML
    private Label labelNivel;

    private List<Object> listaEstilos;

    // Nível temporário para testes
    private String nivelUsuario = "INICIANTE";

    @FXML
    public void initialize() {
        System.out.println("TELA ESTILOS CARREGADA!");
        try {
            criarEstilos();
            exibirEstilos();
        } catch (Exception e) {
            e.printStackTrace();
            if (labelNivel != null) {
                labelNivel.setText("Erro ao carregar os estilos.");
            }
        }
    }
    private void criarEstilos() throws Exception {
        listaEstilos = new ArrayList<>();
        EstiloArtisticoDAO dao = new EstiloArtisticoDAO();// Busca os estilos cadastrados no banco
        listaEstilos.addAll(dao.listarTodos());
        // Classes utilizadas para criar e associar materiais
        Class<?> classeMaterial = Class.forName("model.Material");
        Class<?> classeTipoMaterial = Class.forName("model.tipoMaterial");
        Class<?> classeEstilo = Class.forName("model.estiloArtistico");
        java.lang.reflect.Constructor<?> construtorMaterial =
                classeMaterial.getConstructor(
                        String.class, String.class, classeTipoMaterial
                );
        Method adicionarMaterial = classeEstilo.getMethod(
                "adicionarMaterial", classeMaterial
        );
        Method getNome = classeEstilo.getMethod("getNome");
        for (Object estilo : listaEstilos) {// Associa materiais aos estilos carregados do banco
            String nomeEstilo = getNome.invoke(estilo).toString();
            switch (nomeEstilo) {
                case "Pop Art":
                    adicionarMaterial.invoke(estilo,construtorMaterial.newInstance("Tinta guache", "Tinta para pintura.", null));
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Papel Canson", "Papel para desenho.", null));
                    break;
                case "Cubismo":
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Lápis grafite", "Material para esboços.", null));
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Régua", "Auxilia na construção das formas.", null));
                    break;
                case "Arte Naïf":
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Tintas acrílicas", "Tintas para pintura.", null));
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Pincéis", "Instrumentos para pintura.", null));
                    break;
                case "Arte Metafísica":
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Tela", "Superfície para pintura.", null));
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Tinta a óleo", "Material para pintura.", null));
                    break;
                case "Expressionismo":
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Tinta guache", "Material para pintura.", null));
                    break;
                case "Impressionismo":
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Tintas a óleo", "Tintas para pintura.", null));
                    break;
                case "Surrealismo":
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Lápis de cor", "Material para ilustração.", null));
                    break;
                case "Romantismo":
                    adicionarMaterial.invoke(estilo, construtorMaterial.newInstance("Tela", "Superfície para pintura.", null));
                    break;
            }
        }
    }
    private void exibirEstilos() throws Exception {
        containerEstilos.getChildren().clear();
        String nivelSelecionado = nivelUsuario.trim().toUpperCase();
        labelNivel.setText("Seu nível: " + nivelSelecionado);
        for (Object estilo : listaEstilos) {
            Method getNivel = estilo.getClass().getMethod("getNivelDificuldade");
            String nivelDoEstilo = getNivel.invoke(estilo).toString()//dificuldade vem do banco como string
                    .trim().toUpperCase();
            if (nivelDoEstilo.equals(nivelSelecionado)) {
                VBox card = criarCard(estilo);
                containerEstilos.getChildren().add(card);
            }
        }
        System.out.println("Nível selecionado: " + nivelSelecionado);
        System.out.println("Quantidade de estilos exibidos: "+ containerEstilos.getChildren().size());
    }
    private VBox criarCard(Object estilo) throws Exception {
        VBox card = new VBox(12);
        card.getStyleClass().add("card-estilo");

        Method getNome = estilo.getClass().getMethod("getNome");
        Method getDescricao = estilo.getClass().getMethod("getDescricao");
        Method getNivel = estilo.getClass().getMethod("getNivelDificuldade");
        Method consultarMateriais = estilo.getClass().getMethod("consultarMateriais");

        Label nome = new Label(getNome.invoke(estilo).toString());
        nome.getStyleClass().add("card-titulo");

        Label descricao = new Label(getDescricao.invoke(estilo).toString());
        descricao.setWrapText(true);
        descricao.getStyleClass().add("card-descricao");

        Label nivel = new Label("Dificuldade: " + getNivel.invoke(estilo).toString());
        nivel.getStyleClass().add("card-nivel");

        List<?> materiais = (List<?>) consultarMateriais.invoke(estilo);
        StringBuilder nomesMateriais = new StringBuilder();
        for (Object material : materiais) {
            Method getNomeMaterial = material.getClass().getMethod("getNome");
            if (nomesMateriais.length() > 0) {
                nomesMateriais.append(", ");
            }
            nomesMateriais.append(getNomeMaterial.invoke(material).toString());
        }
        if (nomesMateriais.length() == 0) {
            nomesMateriais.append("Nenhum material cadastrado.");
        }
        Label materiaisLabel = new Label("Materiais: " + nomesMateriais);
        materiaisLabel.setWrapText(true);
        materiaisLabel.getStyleClass().add("card-materiais");

        card.getChildren().addAll(nome, descricao, nivel, materiaisLabel);
        card.setPrefWidth(300);
        card.setMinHeight(220);
        return card;
    }
}