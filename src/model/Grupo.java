package model;

import java.util.ArrayList;
import java.util.List;

public class Grupo {
    private String nome;
    private List<Participante> participantes;

    public Grupo(String nome) {
        this.nome = nome;
        this.participantes = new ArrayList<>();
    }

    public String getNome() { return nome; }
    public List<Participante> getParticipantes() { return participantes; }

    public void adicionarParticipante(Participante p) throws Exception {
        if (participantes.size() >= 5) {
            throw new Exception("O grupo já atingiu o limite máximo de 5 participantes.");
        }
        participantes.add(p);
    }
    @Override
    public String toString() {
        return nome;
    }

}
