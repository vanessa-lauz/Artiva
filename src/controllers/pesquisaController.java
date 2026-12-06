package controllers;

import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import model.*;
import util.PesquisaTudo;
import util.trocaTela;

import java.util.List;

public class pesquisaController {

    @FXML private TextField barraPesquisa;
    @FXML private ListView<Pesquisa> viewPesquisa;

    private final PesquisaTudo servicoPesquisa = new PesquisaTudo();

    @FXML
    public void initialize() {
        System.out.println(">>> initialize rodou");
        System.out.println(">>> barraPesquisa = " + barraPesquisa);
        System.out.println(">>> viewPesquisa = " + viewPesquisa);
        System.out.println("pesquisaController carregado");
        if (barraPesquisa == null || viewPesquisa == null) {
            System.out.println(">>> ERRO: fx:id não bate com o FXML");
            return;
        }
        mostrarLista(false); // começa escondida

        barraPesquisa.textProperty().addListener((obs, antigo, novo) -> executarPesquisa(novo));

        viewPesquisa.setCellFactory(lv -> new ListCell<Pesquisa>() {
            @Override
            protected void updateItem(Pesquisa item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    String detalhe = (item.getDetalhe() == null || item.getDetalhe().isBlank())
                            ? "" : " - " + item.getDetalhe();
                    setText("[" + item.getCategoria() + "] " + item.getTitulo() + detalhe);
                }
            }
        });

        viewPesquisa.setOnMouseClicked(event -> {
            Pesquisa selecionado = viewPesquisa.getSelectionModel().getSelectedItem();
            if (selecionado != null && event.getClickCount() == 2) {
                abrirResultado(selecionado);
            }
        });
    }

    private void executarPesquisa(String termo) {
        System.out.println("Pesquisando: " + termo);

        if (termo == null || termo.isBlank()) {
            viewPesquisa.getItems().clear();
            mostrarLista(false);
            return;
        }

        List<Pesquisa> resultados = servicoPesquisa.buscar(termo);
        System.out.println("Resultados: " + resultados.size());

        viewPesquisa.getItems().setAll(resultados);
        viewPesquisa.setPrefHeight(Math.min(resultados.size(), 6) * 28 + 2); // no máximo 6 linhas
        mostrarLista(!resultados.isEmpty());
    }

    private void mostrarLista(boolean mostrar) {
        viewPesquisa.setVisible(mostrar);
        viewPesquisa.setManaged(mostrar); // não ocupa espaço quando escondida
    }

    private void abrirResultado(Pesquisa selecionado) {
        Object item = selecionado.getItemOriginal();
        System.out.println("item = " + item + " | tipo = " + (item != null ? item.getClass().getName() : "null"));
        Scene cena = barraPesquisa.getScene();
        System.out.println(">>> abrirResultado novo rodou");

        if (item instanceof Autor) {
            Autor autor = (Autor) item;
            trocaTela.trocarTela(cena, "/telasFXML/telaAutor.fxml", (autorController c) -> {
                c.setAutor(autor);   // AJUSTE: nome do metodo que recebe o autor
            });
        } else if (item instanceof Estilo) {
            Estilo estilo = (Estilo) item;
            trocaTela.trocarTela(cena, "/telasFXML/telaEstilo.fxml", (estiloController c) -> {
                c.setEstilo(estilo);      // AJUSTE
            });
        } else if (item instanceof Material) {
            Material material = (Material) item;
            trocaTela.trocarTela(cena, "/telasFXML/telaMaterial.fxml", (materialController c) -> {
                c.setMaterial(material);  // AJUSTE
            });
        } else if (item instanceof Obra){
            Obra obra =  (Obra) item;
            System.out.println("Obra: " + obra.getNome() + " | cena: " + cena);
            trocaTela.trocarTela(cena,  "/telasFXML/telaObra.fxml", (obraController c) -> {
                c.setObra(obra);
            });
        } else if (item instanceof Tecnica ){
            Tecnica tec= (Tecnica) item;
            trocaTela.trocarTela(cena, "/telasFXML/telaTecnica.fxml", (tecnicaController c) -> {
                c.setTecnica(tec);
            });
        }
    }
}