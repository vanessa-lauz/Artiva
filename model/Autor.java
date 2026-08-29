package br.com.artiva.model;

public class Autor {

    private int idAutor;
    private String nome;
    private String biografia;
    private String periodo;
    private String nacionalidade;

    public Autor(int idAutor, String nome, String biografia, String periodo, String nacionalidade) {
        this.idAutor = idAutor;
        this.nome = nome;
        this.biografia = biografia;
        this.periodo = periodo;
        this.nacionalidade = nacionalidade;
    }

    public int getIdAutor() {
        return idAutor;
    }

    public void setIdAutor(int idAutor) {
        this.idAutor = idAutor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getBiografia() {
        return biografia;
    }

    public void setBiografia(String biografia) {
        this.biografia = biografia;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }
}