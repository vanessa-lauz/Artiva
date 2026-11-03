
package controllers;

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

        Class<?> classeNivel = Class.forName("Nivel");
        Class<?> classeMaterial = Class.forName("Material");
        Class<?> classeTipoMaterial = Class.forName("tipoMaterial");
        Class<?> classeEstilo = Class.forName("estiloArtistico");

        Constructor<?> construtorEstilo = classeEstilo.getConstructor(
                String.class, String.class, classeNivel
        );

        Constructor<?> construtorMaterial = classeMaterial.getConstructor(
                String.class, String.class, classeTipoMaterial
        );

        Method adicionarMaterial = classeEstilo.getMethod(
                "adicionarMaterial", classeMaterial
        );

        // INICIANTE - POP ART
        Object popArt = criarEstilo(
                construtorEstilo, "Pop Art",
                "Movimento artístico que utiliza cores vibrantes e elementos da cultura popular.",
                classeNivel, "INICIANTE"
        );

        adicionarMaterial.invoke(popArt,
                construtorMaterial.newInstance("Tinta guache", "Tinta para pintura.", null));

        adicionarMaterial.invoke(popArt,
                construtorMaterial.newInstance("Papel Canson", "Papel para desenho.", null));

        // INICIANTE - CUBISMO
        Object cubismo = criarEstilo(
                construtorEstilo, "Cubismo",
                "Estilo que representa objetos através de formas geométricas e diferentes perspectivas.",
                classeNivel, "INICIANTE"
        );

        adicionarMaterial.invoke(cubismo,
                construtorMaterial.newInstance("Lápis grafite", "Material para esboços.", null));

        adicionarMaterial.invoke(cubismo,
                construtorMaterial.newInstance("Régua", "Auxilia na construção das formas.", null));

        // INTERMEDIÁRIO - ARTE NAÏF
        Object arteNaif = criarEstilo(
                construtorEstilo, "Arte Naïf",
                "Arte caracterizada pela espontaneidade, simplicidade e representação intuitiva.",
                classeNivel, "INTERMEDIARIO"
        );

        adicionarMaterial.invoke(arteNaif,
                construtorMaterial.newInstance("Tintas acrílicas", "Tintas para pintura.", null));

        adicionarMaterial.invoke(arteNaif,
                construtorMaterial.newInstance("Pincéis", "Instrumentos para pintura.", null));

        // INTERMEDIÁRIO - ARTE METAFÍSICA
        Object arteMetafisica = criarEstilo(
                construtorEstilo, "Arte Metafísica",
                "Estilo que explora cenários misteriosos, perspectivas incomuns e atmosferas enigmáticas.",
                classeNivel, "INTERMEDIARIO"
        );

        adicionarMaterial.invoke(arteMetafisica,
                construtorMaterial.newInstance("Tela", "Superfície para pintura.", null));

        adicionarMaterial.invoke(arteMetafisica,
                construtorMaterial.newInstance("Tinta a óleo", "Material para pintura.", null));

        // AVANÇADO - EXPRESSIONISMO
        Object expressionismo = criarEstilo(
                construtorEstilo, "Expressionismo",
                "Estilo que utiliza cores intensas e formas expressivas para transmitir emoções.",
                classeNivel, "AVANÇADO"
        );

        adicionarMaterial.invoke(expressionismo,
                construtorMaterial.newInstance("Tinta guache", "Material para pintura.", null));

        // AVANÇADO - IMPRESSIONISMO
        Object impressionismo = criarEstilo(
                construtorEstilo, "Impressionismo",
                "Movimento que valoriza a luz, as cores e as impressões visuais.",
                classeNivel, "AVANÇADO"
        );

        adicionarMaterial.invoke(impressionismo,
                construtorMaterial.newInstance("Tintas a óleo", "Tintas para pintura.", null));

        // AVANÇADO - SURREALISMO
        Object surrealismo = criarEstilo(
                construtorEstilo, "Surrealismo",
                "Estilo que explora sonhos, imaginação e elementos do inconsciente.",
                classeNivel, "AVANÇADO"
        );

        adicionarMaterial.invoke(surrealismo,
                construtorMaterial.newInstance("Lápis de cor", "Material para ilustração.", null));

        // AVANÇADO - ROMANTISMO
        Object romantismo = criarEstilo(
                construtorEstilo, "Romantismo",
                "Movimento que valoriza emoções, sentimentos, natureza e dramaticidade.",
                classeNivel, "AVANÇADO"
        );

        adicionarMaterial.invoke(romantismo,
                construtorMaterial.newInstance("Tela", "Superfície para pintura.", null));

        // Adiciona todos os estilos
        listaEstilos.add(popArt);
        listaEstilos.add(cubismo);
        listaEstilos.add(arteNaif);
        listaEstilos.add(arteMetafisica);
        listaEstilos.add(expressionismo);
        listaEstilos.add(impressionismo);
        listaEstilos.add(surrealismo);
        listaEstilos.add(romantismo);
    }

    private Object criarEstilo(
            Constructor<?> construtor,
            String nome,
            String descricao,
            Class<?> classeNivel,
            String nivel
    ) throws Exception {

        Object nivelEnum = Enum.valueOf(
                (Class<Enum>) classeNivel,
                nivel
        );

        return construtor.newInstance(
                nome,
                descricao,
                nivelEnum
        );
    }

    private void exibirEstilos() throws Exception {

        containerEstilos.getChildren().clear();

        String nivelSelecionado = nivelUsuario.trim().toUpperCase();

        labelNivel.setText("Seu nível: " + nivelSelecionado);

        for (Object estilo : listaEstilos) {

            Method getNivel = estilo.getClass().getMethod(
                    "getNivelDificuldade"
            );

            Object nivelEstilo = getNivel.invoke(estilo);

            String nivelDoEstilo = ((Enum<?>) nivelEstilo).name();

            if (nivelDoEstilo.equals(nivelSelecionado)) {

                VBox card = criarCard(estilo);

                containerEstilos.getChildren().add(card);
            }
        }

        System.out.println("Nível selecionado: " + nivelSelecionado);
        System.out.println("Quantidade de estilos exibidos: "
                + containerEstilos.getChildren().size());
    }

    private VBox criarCard(Object estilo) throws Exception {

        VBox card = new VBox(12);

        card.getStyleClass().add("card-estilo");

        Method getNome = estilo.getClass().getMethod("getNome");
        Method getDescricao = estilo.getClass().getMethod("getDescricao");
        Method getNivel = estilo.getClass().getMethod("getNivelDificuldade");
        Method consultarMateriais = estilo.getClass().getMethod("consultarMateriais");

        Label nome = new Label(
                getNome.invoke(estilo).toString()
        );

        nome.getStyleClass().add("card-titulo");

        Label descricao = new Label(
                getDescricao.invoke(estilo).toString()
        );

        descricao.setWrapText(true);
        descricao.getStyleClass().add("card-descricao");

        Label nivel = new Label(
                "Dificuldade: " + getNivel.invoke(estilo).toString()
        );

        nivel.getStyleClass().add("card-nivel");

        List<?> materiais = (List<?>) consultarMateriais.invoke(estilo);

        StringBuilder nomesMateriais = new StringBuilder();

        for (Object material : materiais) {

            Method getNomeMaterial = material.getClass().getMethod("getNome");

            if (nomesMateriais.length() > 0) {
                nomesMateriais.append(", ");
            }

            nomesMateriais.append(
                    getNomeMaterial.invoke(material).toString()
            );
        }

        if (nomesMateriais.length() == 0) {
            nomesMateriais.append("Nenhum material cadastrado.");
        }

        Label materiaisLabel = new Label(
                "Materiais: " + nomesMateriais
        );

        materiaisLabel.setWrapText(true);
        materiaisLabel.getStyleClass().add("card-materiais");

        card.getChildren().addAll(
                nome,
                descricao,
                nivel,
                materiaisLabel
        );

        card.setPrefWidth(300);
        card.setMinHeight(220);

        return card;
    }
}
