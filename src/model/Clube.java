package model;

import java.util.Objects;

public class Clube {
    private String nome;

    public Clube(String nome) { this.nome = nome; }

    public String getNome() { return nome; }
    @Override
    public String toString() {
        return nome;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Clube clube = (Clube) obj;
        return Objects.equals(nome, clube.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome);
    }

}
