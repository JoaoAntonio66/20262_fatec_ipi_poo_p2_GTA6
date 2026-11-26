package br.com.fatec;

import java.util.Random;

public class TestePiloto {
    public static void main(String[] args) {
        Random gerador = new Random();
        Carro cheetah = new Carro("Grotti Cheetah", 500);
        Piloto lucia = new Piloto("Lucia", cheetah);

        System.out.println(lucia);

        lucia.correr(gerador, false);
        System.out.println("Tempo sem nitro:\n" + lucia.getTempo() + "s");

        lucia.correr(gerador, true);
        System.out.println("Tempo com nitro:\n" + lucia.getTempo() + "s");

        lucia.somarPontos(10);
        lucia.registrarVitoria();
        System.out.println(lucia);

        Piloto outraLucia = new Piloto("Lucia", new Carro("Dinka Blista", 200));
        System.out.println("Iguais? " + lucia.equals(outraLucia));
    }
}