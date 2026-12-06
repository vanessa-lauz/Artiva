package model;

public class Pesquisa {
    private final String categoria;
    private final String titulo;
    private final String detalhe;
    private final Object itemOriginal;

    public Pesquisa(String categoria, String titulo, String detalhe, Object itemOriginal) {
        this.categoria = categoria;
        this.titulo = titulo;
        this.detalhe = detalhe;
        this.itemOriginal = itemOriginal;
    }

    public String getCategoria() { return categoria; }
    public String getTitulo() { return titulo; }
    public String getDetalhe() { return detalhe; }
    public Object getItemOriginal() { return itemOriginal; }

    public boolean contem(String termoLower) {
        return (categoria != null && categoria.toLowerCase().contains(termoLower))
                || (titulo != null && titulo.toLowerCase().contains(termoLower))
                || (detalhe != null && detalhe.toLowerCase().contains(termoLower));
    }
}