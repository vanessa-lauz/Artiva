package model;

public class Tecnica {
    private int idTecnica;
    private String nome;
    private String descricao;

    public Tecnica(int idTecnica, String nome, String descricao) {
        this.idTecnica = idTecnica;
        this.nome = nome;
        this.descricao = descricao;
    }
    public Tecnica(String nome){
        this.nome = nome;
    }
    public int getIdTecnica() {
        return idTecnica;
    }

    public void setIdTecnica(int idTecnica) {
        this.idTecnica = idTecnica;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}