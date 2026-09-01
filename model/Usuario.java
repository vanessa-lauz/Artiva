package SoftwarePOO.model;

public class Usuario {
    private int idUsuario;
    private String nome;
    private String nivel;

    public Usuario(int idUsuario, String nome, String nivel) {
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.nivel = nivel;
    }

    public Usuario(String nome, String nivel) {
        this.nome = nome;
        this.nivel = nivel;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }
}