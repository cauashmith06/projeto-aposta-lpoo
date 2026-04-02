package controller;

import model.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.time.format.DateTimeFormatter;

public class SistemaController {
    private List<Grupo> grupos;
    private List<Partida> partidas;
    private List<Aposta> apostas;
    private List<Campeonato> campeonatos;
    private List<Clube> clubesDisponiveisGlobais;

    public SistemaController() {
        this.grupos = new ArrayList<>();
        this.partidas = new ArrayList<>();
        this.apostas = new ArrayList<>();
        this.campeonatos = new ArrayList<>();
        this.clubesDisponiveisGlobais = new ArrayList<>();
        this.clubesDisponiveisGlobais.add(new Clube("Flamengo"));
        this.clubesDisponiveisGlobais.add(new Clube("Palmeiras"));
        this.clubesDisponiveisGlobais.add(new Clube("São Paulo"));
        this.clubesDisponiveisGlobais.add(new Clube("Corinthians"));
        this.clubesDisponiveisGlobais.add(new Clube("Cruzeiro"));
        this.clubesDisponiveisGlobais.add(new Clube("Atlético Mineiro"));
        this.clubesDisponiveisGlobais.add(new Clube("Grêmio"));
        this.clubesDisponiveisGlobais.add(new Clube("Vasco da Gama"));
    }

    public List<Campeonato> getCampeonatos() { return campeonatos; }
    public List<Partida> getPartidas() { return partidas; }
    public List<Grupo> getGrupos() { return grupos; }

    public Partida criarPartida(Campeonato campeonato, Clube mandante, Clube visitante, String dataHoraStr) throws Exception {
        if (campeonato == null) throw new Exception("Selecione um campeonato.");
        if (mandante == null || visitante == null) throw new Exception("Selecione os clubes mandante e visitante.");
        if (mandante.equals(visitante)) throw new Exception("O clube mandante e visitante não podem ser o mesmo.");

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        LocalDateTime dataHora;
        try {
            dataHora = LocalDateTime.parse(dataHoraStr, formatter);
        } catch (Exception e) {
            throw new Exception("Formato de data/hora inválido. Use o padrão dd/MM/yyyy HH:mm");
        }

        Partida novaPartida = new Partida(campeonato, mandante, visitante, dataHora);
        partidas.add(novaPartida);
        return novaPartida;
    }

    public Campeonato criarCampeonato(String nome) throws Exception {
        if (nome == null || nome.trim().isEmpty()) {
            throw new Exception("O nome do campeonato não pode estar vazio.");
        }
        Campeonato novoCamp = new Campeonato(nome);
        campeonatos.add(novoCamp);
        return novoCamp;
    }

    public List<Clube> getClubesDisponiveisGlobais() {
        return clubesDisponiveisGlobais;
    }

    public void vincularClubeAoCampeonato(Clube clube, Campeonato campeonato) throws Exception {
        if (clube == null) throw new Exception("Selecione um clube.");
        if (campeonato == null) throw new Exception("Selecione um campeonato.");

        if (campeonato.getClubes().contains(clube)) {
            throw new Exception("O clube '" + clube.getNome() + "' já está participando deste campeonato!");
        }

        campeonato.adicionarClube(clube);
    }


    public Grupo criarGrupo(String nome) throws Exception {
        if (nome == null || nome.trim().isEmpty()) {
            throw new Exception("O nome do grupo não pode estar vazio.");
        }
        if (grupos.size() >= 5) {
            throw new Exception("O sistema comporta no máximo 5 grupos.");
        }
        Grupo novoGrupo = new Grupo(nome);
        grupos.add(novoGrupo);
        return novoGrupo;
    }

    public Participante cadastrarParticipanteNoGrupo(String nome, Grupo grupo) throws Exception {
        if (nome == null || nome.trim().isEmpty()) {
            throw new Exception("O nome do participante não pode estar vazio.");
        }
        if (grupo == null) {
            throw new Exception("Selecione um grupo válido.");
        }

        Participante novoParticipante = new Participante(nome);
        grupo.adicionarParticipante(novoParticipante);
        return novoParticipante;
    }


    public void registrarAposta(Participante p, Partida partida, int golsM, int golsV) throws Exception {
        if (p == null) throw new Exception("Selecione um participante.");
        Aposta aposta = new Aposta(p, partida, golsM, golsV);
        apostas.add(aposta);
    }

    public void atualizarResultado(Partida partida, int golsM, int golsV) {
        partida.registrarResultado(golsM, golsV);
        for (Aposta aposta : apostas) {
            if (aposta.calcularPontos() > 0) {
                aposta.getParticipante().adicionarPontos(aposta.calcularPontos());
            }
        }
    }
}