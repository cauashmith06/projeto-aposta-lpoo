package model;

public class Participante extends Usuario {
    private int pontuacaoTotal;

    public Participante(String nome) {
        super(nome);
        this.pontuacaoTotal = 0;
    }

    @Override
    public String exibirPapel() { return "Participante"; }

    public int getPontuacaoTotal() { return pontuacaoTotal; }
    public void adicionarPontos(int pontos) { this.pontuacaoTotal += pontos; }
}
