package util;

import dao.AutorDAO;
import dao.EstiloDAO;
import dao.MaterialDAO;
import dao.ObraDAO;
import dao.TecnicaDAO;
import model.*;

import java.util.ArrayList;
import java.util.List;

public class PesquisaTudo {

    private final AutorDAO autorDAO = new AutorDAO();
    private final EstiloDAO estiloDAO = new EstiloDAO();
    private final MaterialDAO materialDAO = new MaterialDAO();
    private final ObraDAO obraDAO = new ObraDAO();
    private final TecnicaDAO tecnicaDAO = new TecnicaDAO();

    public List<Pesquisa> buscar(String termo) {
        String busca = (termo == null) ? "" : termo.trim().toLowerCase();
        List<Pesquisa> todos = new ArrayList<>();

        for (Autor autor : autorDAO.listarTodos()) {
            String detalhe = autor.getNacionalidade() != null ? autor.getNacionalidade() : "";
            todos.add(new Pesquisa("Autor", autor.getNome(), detalhe, autor));
        }

        for (Estilo estilo : estiloDAO.listarTodos()) {
            todos.add(new Pesquisa("Estilo", estilo.getNome(), estilo.getDescricao(), estilo));
        }

        for (Material mat : materialDAO.listarTodas()) {
            String tipoStr = mat.getTipo() != null ? mat.getTipo().name() : "";
            todos.add(new Pesquisa("Material / Técnica", mat.getNome(), tipoStr, mat));
        }

        for (Obra obra : obraDAO.listarTodas()){
            String detalhe=obra.getNomeAutor()!=null ? obra.getNomeAutor() : "";
            todos.add(new Pesquisa("Obra", obra.getNome(), detalhe, obra));
        }

        for (Tecnica tecnica : tecnicaDAO.listarTodas()){
            String detalhe=tecnica.getDescricao()!=null ? tecnica.getDescricao() : "";
            todos.add(new Pesquisa("Tecnica", tecnica.getNome(), detalhe, tecnica));
        }

        if (busca.isEmpty()) {
            return todos;
        }

        return todos.stream()
                .filter(r -> r.contem(busca))
                .toList();
    }
}