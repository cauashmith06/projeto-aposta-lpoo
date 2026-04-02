package model;

import java.time.LocalDateTime;

public class Aposta {
    private Participante participante;
    private Partida partida;
    private int palpiteMandante;
    private int palpiteVisitante;

    public Aposta(Participante participante, Partida partida, int palpiteMandante, int palpiteVisitante) throws Exception {
        if (LocalDateTime.now().isAfter(partida.getDataHora().minusMinutes(20))) {
            throw new Exception("Apostas encerradas. Faltam menos de 20 minutos para a partida.");
        }
        this.participante = participante;
        this.partida = partida;
        this.palpiteMandante = palpiteMandante;
        this.palpiteVisitante = palpiteVisitante;
    }

    public Participante getParticipante() { return participante; }

    public int calcularPontos() {
        if (!partida.isFinalizada()) return 0;
        return calcularPontos(partida.getGolsMandante(), partida.getGolsVisitante());
    }

    private int calcularPontos(int realMandante, int realVisitante) {
        if (palpiteMandante == realMandante && palpiteVisitante == realVisitante) {
            return 10;
        }

        boolean palpiteEmpate = palpiteMandante == palpiteVisitante;
        boolean realEmpate = realMandante == realVisitante;
        boolean palpiteVitoriaMandante = palpiteMandante > palpiteVisitante;
        boolean realVitoriaMandante = realMandante > realVisitante;
        boolean palpiteVitoriaVisitante = palpiteMandante < palpiteVisitante;
        boolean realVitoriaVisitante = realMandante < realVisitante;

        if ((palpiteEmpate && realEmpate) ||
                (palpiteVitoriaMandante && realVitoriaMandante) ||
                (palpiteVitoriaVisitante && realVitoriaVisitante)) {
            return 5;
        }

        return 0;
    }
}
