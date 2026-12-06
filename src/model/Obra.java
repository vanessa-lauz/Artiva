package model;

public class Obra implements ItemExplorar{
    private int idObra;
    private String nome;
    private String descricao;
    private String ano;
    private String imagem;//nome arquivo
    private String dificuldade;
    private int idAutor;//chave estrangeira
    private String nomeAutor;//nome vindo do JOIN
    private int idEstilo;
    private String estilo;//nome vindo do join
    private int idTecnica;
    private String tecnica;//nome vindo do join
    public Obra(int idObra, String nome, String descricao, String ano, String imagem, String dificuldade, int idAutor, String nomeAutor, int idEstilo, String estilo, int idTecnica, String tecnica) {
        this.idObra = idObra;
        this.nome = nome;
        this.descricao = descricao;
        this.ano=ano;
        this.idAutor = idAutor;
        this.nomeAutor = nomeAutor;
        this.imagem = imagem;
        this.dificuldade=dificuldade;
        this.idEstilo = idEstilo;
        this.estilo = estilo;
        this.idTecnica = idTecnica;
        this.tecnica = tecnica;
    }
    public Obra(String nome){
        this.nome= nome;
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
    public String getAno(){
        return ano;
    }
    public int getIdAutor() {
        return idAutor;
    }
    public String getNomeAutor() {
        return nomeAutor;
    }
    public String getImagem() {
        return imagem;
    }
    public String getDificuldade() {
        return dificuldade;
    }
    public int getIdEstilo() {
        return idEstilo;
    }
    public String getEstilo() {
        return estilo;
    }
    public String getTecnica() {
        return tecnica;
    }
    public int getIdTecnica() {
        return idTecnica;
    }
}