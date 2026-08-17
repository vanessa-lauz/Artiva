package SoftwarePOO;
import java.util.List;
import java.util.ArrayList;
public class estiloArtistico {
    private String nome;
    private String descricao;
    private Nivel nivelDificuldade;
    private List<Material>materiais;//variável materiais vai ser uma lista da classe Material
    public estiloArtistico(String nomeEstilo, String descricaoEstilo, Nivel nivelDificuldadeEstilo){//constructor
        this.nome= nomeEstilo;
        this.descricao= descricaoEstilo;
        this.nivelDificuldade= nivelDificuldadeEstilo;
        this.materiais=new ArrayList<>();
    }
    public String consultarEstilo(){
        String resultado="";
        for(Material material:materiais){// Para cada objeto Material da lista "materiais", o objeto atual é chamado de "material"
            resultado+="Materiais: "+material.getNome();
        }
        resultado+= "\nNome: " + getNome()+ "\nDescrição: " + getDescricao()+ "\nNível: " + getNivelDificuldade();
        return resultado;
    }
    public void adicionarMaterial(Material material){
        materiais.add(material);
    }
    public String getNome() {
        return nome;
    }
    public String getDescricao() {
        return descricao;
    }
    public Nivel getNivelDificuldade() {
        return nivelDificuldade;
    }
    public List<Material> consultarMateriais(){
        for (int i=0; i< materiais.size(); i++){
            System.out.println(materiais.get(i).getNome());//get o material baseado no tamanho da classe materiais e depois o nome dele
        }
        return materiais;
    }
}