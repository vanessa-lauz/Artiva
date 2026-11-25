package model;

import java.util.List;
import java.util.ArrayList;
public class Estilo {
    private int idEstilo;
    private String nome;
    private String descricao;
    private String nivelDificuldade;
    private String imagem;
    private List<Material>materiais;//variável materiais vai ser uma lista da classe model.Material
    public Estilo(int idEstilo, String nomeEstilo, String descricaoEstilo, String imagem){//constructor
        this.idEstilo = idEstilo;
        this.nome= nomeEstilo;
        this.descricao= descricaoEstilo;
        this.materiais=new ArrayList<>();
        this.imagem=imagem;
    }
    public String getNivelDificuldade() {
        return nivelDificuldade;
    }

    public void setNivelDificuldade(String nivelDificuldade) {
        this.nivelDificuldade = nivelDificuldade;
    }
    public String consultarEstilo(){
        String resultado="";
        for(Material material:materiais){// Para cada objeto model.Material da lista "materiais", o objeto atual é chamado de "material"
            resultado+="Materiais: "+material.getNome();
        }
        resultado+= "\nNome: " + getNome()+ "\nDescrição: " + getDescricao();
        return resultado;
    }
    public void adicionarMaterial(Material material){
        materiais.add(material);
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
    public int getIdEstilo() {
        return idEstilo;
    }
    public String getImagem() {
        return imagem;
    }
    public void setImagem(String imagem) {
        this.imagem = imagem;
    }
    public List<Material> consultarMateriais(){
        for (int i=0; i< materiais.size(); i++){
            System.out.println(materiais.get(i).getNome());//get o material baseado no tamanho da classe materiais e depois o nome dele
        }
        return materiais;
    }
}