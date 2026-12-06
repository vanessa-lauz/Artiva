package model;
import java.util.List;
import java.util.ArrayList;

public class Autor implements ItemExplorar{
    private int idAutor;
    private String nome;
    private Estilo estiloPrincipal;
    private List<Estilo> estiloSecundarios;
    private String biografia;
    private String periodo;
    private String nacionalidade;
    private String imagem;

    public Autor(int idAutor, String nome, String biografia, String periodo, String nacionalidade, String imagem) {
        this.idAutor = idAutor;
        this.nome = nome;
        this.estiloSecundarios = new ArrayList<>();
        this.biografia = biografia;
        this.periodo = periodo;
        this.nacionalidade = nacionalidade;
        this.imagem = imagem;
    }

    public Autor(String nome) {
        this.nome = nome;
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

    public void setEstiloPrincipal(Estilo estiloPrincipal) {
        this.estiloPrincipal = estiloPrincipal;
    }

    public void adicionarEstiloSecundario(Estilo estilo) {
        this.estiloSecundarios.add(estilo);
    }

    public Estilo getEstiloPrincipal() {
        return estiloPrincipal;
    }

    public void setEstiloSecundarios(List<Estilo> estiloSecundarios) {
        this.estiloSecundarios = estiloSecundarios;
    }
    public List<Estilo> getEstiloSecundarios() {
        return estiloSecundarios;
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
    public String getImagem() {
        return imagem;
    }
    public void setImagem(String imagem) {
        this.imagem = imagem;
    }
}