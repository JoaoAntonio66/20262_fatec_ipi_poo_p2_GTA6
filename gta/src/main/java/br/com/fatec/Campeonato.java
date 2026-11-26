package br.com.fatec;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class Campeonato {
    private static final int[] PONTOS = {10, 6, 3, 1};
    private List<Piloto> pilotos;

    public Campeonato() {
        this.pilotos = new ArrayList<>();
    }

    public void inscrever(Piloto piloto) {
        if (this.pilotos.contains(piloto)) {
            System.out.println("Piloto repetido");
            return;
        }
        if (this.pilotos.size() >= 4) {
            System.out.println("Grid cheio");
            return;
        }
        this.pilotos.add(piloto);
    }

    public void registrarCorrida(List<Piloto> chegada) {
        for (int i = 0; i < chegada.size() && i < PONTOS.length; i++) {
            chegada.get(i).somarPontos(PONTOS[i]);
        }
        if (!chegada.isEmpty()) {
            chegada.get(0).registrarVitoria();
        }
    }

    public List<Piloto> disputarCorrida(Random gerador, Piloto jogador, boolean nitro) {
        for (Piloto p : this.pilotos) {
            boolean usaNitro = nitro && p.equals(jogador);
            p.correr(gerador, usaNitro);
        }

        List<Piloto> chegada = new ArrayList<>(this.pilotos);
        chegada.sort(Comparator.comparingInt(Piloto::getTempo));
        registrarCorrida(chegada);
        return chegada;
    }

    public List<Piloto> getClassificacao() {
        List<Piloto> classificacao = new ArrayList<>(this.pilotos);
        classificacao.sort(
            Comparator.comparingInt(Piloto::getPontos).reversed()
                .thenComparing(Comparator.comparingInt(Piloto::getVitorias).reversed())
                .thenComparing(Piloto::getNome)
        );
        return classificacao;
    }
}