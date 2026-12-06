package util;

import javafx.scene.Node;

public class Navegacao {
    public static final String TELA_INICIAL = "/telasFXML/telaInicial.fxml";
    public static final String TELA_AUTORES = "/telasFXML/telaExplorar.fxml";
    public static final String TELA_OBRAS = "/telasFXML/telaObras.fxml";
    public static final String TELA_ESTILOS = "/telasFXML/telaEstilos.fxml";
    public static final String TELA_TECNICAS = "/telasFXML/telaTecnicas.fxml";
    public static final String TELA_MATERIAIS = "/telasFXML/telaMateriais.fxml";

    public static void irPara(Node origem, String fxml) {
        if (origem == null || origem.getScene() == null) return;
        trocaTela.<Object>trocarTela(origem.getScene(), fxml, null);
    }

    public static void voltarParaInicio(Node origem) {
        irPara(origem, TELA_INICIAL);
    }
}