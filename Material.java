package SoftwarePOO;

public class Material {
    public String nome;
    public String descricao;
    public tipoMaterial tipo;
    public Material(String nomeMat, String descricaoMat, tipoMaterial tipoMat){
        this.nome= nomeMat;
        this.descricao= descricaoMat;
        this.tipo= tipoMat;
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
