package model;

public class Obra {
    private int idObra;
    private String nome;
    private String descricao;
    private String autor;
    private String caminhoImagem;
    public Obra(int idObra, String nome, String descricao, String autor, String caminhoImagem) {
        this.idObra = idObra;
        this.nome = nome;
        this.descricao = descricao;
        this.autor = autor;
        this.caminhoImagem = caminhoImagem;
    }
    public int getIdObra() {
        return idObra;
    }
    public String getNome() {
        return nome;
    }
    public String getDescricao() {
        return descricao;
    }
    public String getAutor() {
        return autor;
    }
    public String getCaminhoImagem() {
        return caminhoImagem;
    }
}