package util;

import javafx.geometry.Side;
import javafx.scene.control.Button;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;

public class MenuTipoExplorar {

    public static void ligar(Button botao, String telaAtual) {
        if (botao == null) return;
        ContextMenu menu = new ContextMenu();
        adicionar(menu, botao, "Autores", Navegacao.TELA_AUTORES, telaAtual);
        adicionar(menu, botao, "Obras", Navegacao.TELA_OBRAS, telaAtual);
        adicionar(menu, botao, "Estilos", Navegacao.TELA_ESTILOS, telaAtual);
        adicionar(menu, botao, "Técnicas", Navegacao.TELA_TECNICAS, telaAtual);
        adicionar(menu, botao, "Materiais", Navegacao.TELA_MATERIAIS, telaAtual);
        botao.setOnAction(e -> menu.show(botao, Side.BOTTOM, 0, 4));
    }

    private static void adicionar(ContextMenu menu, Button botao, String rotulo, String tela, String telaAtual) {
        if (tela.equals(telaAtual)) return;
        MenuItem item = new MenuItem(rotulo);
        item.setOnAction(e -> Navegacao.irPara(botao, tela));
        menu.getItems().add(item);
    }
}