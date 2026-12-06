package model;

public class Tecnica implements ItemExplorar{
    private int idTecnica;
    private String nome;
    private String descricao;
    private String imagem;

    public Tecnica(int idTecnica, String nome, String descricao, String imagem) {
        this.idTecnica = idTecnica;
        this.nome = nome;
        this.descricao = descricao;
        this.imagem = imagem;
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
    public String getImagem() {
        return imagem;
    }
    public void setImagem(String imagem) {
        this.imagem = imagem;
    }
}