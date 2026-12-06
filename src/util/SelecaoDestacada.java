package util;

import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import model.ItemExplorar;

import java.util.ArrayList;
import java.util.List;

// Cuida da grade de cartões: seleção com 1 clique, abrir com 2 cliques, brilho, páginas e pesquisa.
public class SelecaoDestacada {

    // quem usa a seleção diz o que fazer no duplo clique
    public interface AoAbrir {
        void abrir(ItemExplorar item);
    }

    private static final DropShadow BRILHO = new DropShadow(12, Color.web("#CA5617"));

    private Pane[] quadros;
    private ImageView[] imagens;
    private Label[] nomes;
    private Pane[] placas;                                  // plaquinhas dos nomes (opcional)
    private Button botaoAnterior, botaoProximo;
    private AoAbrir aoAbrir;

    private List<ItemExplorar> todos = new ArrayList<>();   // todos os itens
    private List<ItemExplorar> itens = new ArrayList<>();   // os que aparecem (depois da pesquisa)
    private ItemExplorar selecionado;
    private String termo = "";
    private int pagina = 0;

    public SelecaoDestacada(Pane[] quadros, ImageView[] imagens, Label[] nomes) {
        this.quadros = quadros;
        this.imagens = imagens;
        this.nomes = nomes;

        for (int i = 0; i < quadros.length; i++) {
            if (quadros[i] == null) {
                System.out.println("SELECAO: falta o painel do cartão " + (i + 1) + " (fx:id) no FXML");
                continue;
            }
            if (imagens[i] == null) System.out.println("SELECAO: falta a imagem do cartão " + (i + 1));
            if (nomes[i] == null) System.out.println("SELECAO: falta o nome do cartão " + (i + 1));
            ligarClique(quadros[i], i);
        }
    }

    public void setAoAbrir(AoAbrir aoAbrir) {
        this.aoAbrir = aoAbrir;
    }

    public void adicionarPlacas(Pane[] placas) {
        this.placas = placas;
        for (int i = 0; i < placas.length; i++) {
            if (placas[i] != null) ligarClique(placas[i], i);
        }
    }

    public void ligarBotoesPagina(Button anterior, Button proximo) {
        this.botaoAnterior = anterior;
        this.botaoProximo = proximo;
    }

    // filtra pelo nome enquanto a pessoa digita; se a tela não tiver a barra, não faz nada
    public void ligarPesquisa(TextField campo) {
        if (campo == null) return;
        campo.textProperty().addListener((obs, antigo, novo) -> filtrar(novo));
    }

    private void ligarClique(Pane painel, int posicao) {
        painel.setCursor(Cursor.HAND);
        painel.setPickOnBounds(true);
        painel.addEventFilter(MouseEvent.MOUSE_CLICKED, e -> aoClicar(e, posicao));
    }

    // um clique seleciona, dois cliques abrem
    private void aoClicar(MouseEvent e, int posicao) {
        if (e.getButton() != MouseButton.PRIMARY) return;
        int indice = pagina * quadros.length + posicao;
        if (indice >= itens.size()) return;
        e.consume();

        selecionado = itens.get(indice);
        if (e.getClickCount() == 2) {
            if (aoAbrir != null) aoAbrir.abrir(selecionado);
        } else {
            atualizarDestaque();
        }
    }

    // aceita List<Autor>, List<Obra>, List<Material>... (qualquer lista de ItemExplorar)
    public void setItens(List<? extends ItemExplorar> novos) {
        todos = new ArrayList<>();
        if (novos != null) todos.addAll(novos);
        aplicarFiltro();
    }

    public void filtrar(String texto) {
        termo = (texto == null) ? "" : texto.trim().toLowerCase();
        pagina = 0;
        aplicarFiltro();
    }

    private void aplicarFiltro() {
        itens = new ArrayList<>();
        for (ItemExplorar item : todos) {
            String nome = (item.getNome() == null) ? "" : item.getNome().toLowerCase();
            if (termo.isEmpty() || nome.contains(termo)) {
                itens.add(item);
            }
        }
        if (selecionado != null && !itens.contains(selecionado)) selecionado = null;
        int ultimaPagina = Math.max(0, (itens.size() - 1) / quadros.length);
        if (pagina > ultimaPagina) pagina = ultimaPagina;
        mostrar();
    }

    public void mostrar() {
        int inicio = pagina * quadros.length;
        for (int i = 0; i < quadros.length; i++) {
            if (quadros[i] == null) continue;
            int indice = inicio + i;
            boolean existe = indice < itens.size();

            quadros[i].setVisible(existe);
            quadros[i].setManaged(existe);
            if (placas != null && placas[i] != null) {
                placas[i].setVisible(existe);
                placas[i].setManaged(existe);
            }
            if (existe) {
                ItemExplorar item = itens.get(indice);
                if (nomes[i] != null) nomes[i].setText(item.getNome());
                if (imagens[i] != null) imagens[i].setImage(SeletorImagem.carregar(item.getImagem()));
            }
        }
        atualizarDestaque();
        if (botaoAnterior != null) botaoAnterior.setDisable(pagina == 0);
        if (botaoProximo != null) botaoProximo.setDisable((pagina + 1) * quadros.length >= itens.size());
    }

    // só o item selecionado fica com brilho
    public void atualizarDestaque() {
        for (int i = 0; i < quadros.length; i++) {
            int indice = pagina * quadros.length + i;
            boolean sel = selecionado != null && indice < itens.size() && itens.get(indice) == selecionado;
            if (quadros[i] != null) quadros[i].setEffect(sel ? BRILHO : null);
            if (placas != null && placas[i] != null) placas[i].setEffect(sel ? BRILHO : null);
        }
    }

    public void proxima() {
        if ((pagina + 1) * quadros.length < itens.size()) {
            pagina++;
            selecionado = null;
            mostrar();
        }
    }

    public void anterior() {
        if (pagina > 0) {
            pagina--;
            selecionado = null;
            mostrar();
        }
    }

    public ItemExplorar getSelecionado() {
        return selecionado;
    }

    public Scene getScene() {
        for (Pane q : quadros) {
            if (q != null && q.getScene() != null) return q.getScene();
        }
        return null;
    }
}