package model;

import java.util.ArrayList;
import java.util.List;

public class Campeonato {
    private String nome;
    private List<Clube> clubes;

    public Campeonato(String nome) {
        this.nome = nome;
        this.clubes = new ArrayList<>();
    }

    public String getNome() { return nome; }
    public List<Clube> getClubes() { return clubes; }

    public void adicionarClube(Clube clube) throws Exception {
        if (clubes.size() >= 8) {
            throw new Exception("O campeonato já atingiu o limite máximo de 8 clubes.");
        }
        this.clubes.add(clube);
    }
    @Override
    public String toString() {
        return nome;
    }

}
