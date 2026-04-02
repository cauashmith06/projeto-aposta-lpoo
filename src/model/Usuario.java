package model;

public abstract class Usuario {
    private String nome;
    public Usuario(String nome) {
        this.nome = nome;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public abstract String exibirPapel();

    @Override
    public String toString() {
        return getNome();
    }
}

