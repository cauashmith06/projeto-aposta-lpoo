package model;

import java.time.LocalDateTime;

public class Partida {
    private Clube mandante;
    private Clube visitante;
    private LocalDateTime dataHora;
    private int golsMandante;
    private int golsVisitante;
    private boolean finalizada;
    private Campeonato campeonato;

    public Partida(Campeonato campeonato, Clube mandante, Clube visitante, LocalDateTime dataHora) {
        this.campeonato = campeonato;
        this.mandante = mandante;
        this.visitante = visitante;
        this.dataHora = dataHora;
        this.finalizada = false;
    }

    public void registrarResultado(int golsMandante, int golsVisitante) {
        this.golsMandante = golsMandante;
        this.golsVisitante = golsVisitante;
        this.finalizada = true;
    }

    public Clube getMandante() { return mandante; }
    public Clube getVisitante() { return visitante; }
    public LocalDateTime getDataHora() { return dataHora; }
    public int getGolsMandante() { return golsMandante; }
    public int getGolsVisitante() { return golsVisitante; }
    public boolean isFinalizada() { return finalizada; }

    public Campeonato getCampeonato() {
        return campeonato;
    }

    @Override
    public String toString() {
        java.time.format.DateTimeFormatter fmt = java.time.format.DateTimeFormatter.ofPattern("dd/MM HH:mm");
        return mandante.getNome() + " x " + visitante.getNome() + " (" + dataHora.format(fmt) + ")";
    }
}
