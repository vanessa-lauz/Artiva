package model;

public class Material {
    private int idMaterial;
    public String nome;
    public String descricao;
    public tipoMaterial tipo;
    public Material(int idMaterial, String nomeMat, String descricaoMat, tipoMaterial tipoMat){
        this.idMaterial=idMaterial;
        this.nome= nomeMat;
        this.descricao= descricaoMat;
        this.tipo= tipoMat;
    }
    public Material(String nome){
        this.nome= nome;
    }
    public String getNome(){
        return nome;
    }
    public String getDescricao(){
        return descricao;
    }
    public tipoMaterial getTipo(){
        return tipo;
    }
}
