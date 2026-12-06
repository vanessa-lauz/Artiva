package model;

public class Material implements ItemExplorar{
    private int idMaterial;
    public String nome;
    public String descricao;
    public tipoMaterial tipo;
    private String imagem;
    public Material(int idMaterial, String nomeMat, String descricaoMat, tipoMaterial tipoMat, String imagem) {
        this.idMaterial=idMaterial;
        this.nome= nomeMat;
        this.descricao= descricaoMat;
        this.tipo= tipoMat;
        this.imagem= imagem;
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
    public void setIdMaterial(int idMaterial){
        this.idMaterial=idMaterial;
    }
    public int getIdMaterial(){
        return idMaterial;
    }
    public String getImagem(){
        return imagem;
    }
    public void setImagem(String imagem){
        this.imagem= imagem;
    }
}
