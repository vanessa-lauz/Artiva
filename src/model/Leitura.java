package model;

public class Leitura {
    private int idLeitura;
    private String titulo;
    private String texto;

    public Leitura(int idLeitura, String titulo, String texto) {
        this.idLeitura = idLeitura;
        this.titulo = titulo;
        this.texto = texto;
    }

    public int getIdLeitura() { return idLeitura; }
    public String getTitulo() { return titulo; }
    public String getTexto() { return texto; }
}