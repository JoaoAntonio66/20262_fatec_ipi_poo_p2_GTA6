package br.com.fatec;

import java.util.Objects;
import java.util.Random;
import lombok.Getter;

@Getter
public class Piloto {
    private String nome;
    private Carro carro;
    private int pontos;
    private int vitorias;
    private int tempo;

    public Piloto(String nome, Carro carro) {
        this.nome = nome;
        this.carro = carro;
        this.pontos = 0;
        this.vitorias = 0;
        this.tempo = 0;
    }

    public void correr(Random gerador, boolean nitro) {
        int total = 0;
        int tempoVolta = this.carro.getTempoDeVolta();

        for (int i = 0; i < 3; i++) {
            int atraso = gerador.nextInt(5);
            total += tempoVolta + atraso;
        }

        if (nitro) {
            total -= 10;
        }

        this.tempo = total;
    }

    public void somarPontos(int pontos) {
        this.pontos += pontos;
    }

    public void registrarVitoria() {
        this.vitorias++;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Piloto outro)) {
            return false;
        }
        return Objects.equals(this.nome, outro.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.nome);
    }

    @Override
    public String toString() {
        return nome + " " + pontos + " pontos\n" + vitorias + " vitoria(s)";
    }
}