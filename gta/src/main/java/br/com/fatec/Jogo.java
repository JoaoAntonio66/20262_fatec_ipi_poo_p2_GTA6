package br.com.fatec;

import java.util.Comparator;
import java.util.List;
import java.util.Random;
import javax.swing.JOptionPane;

public class Jogo {

    private static final int CORRIDAS = 3;
    private static final int NITROS = 2;

    public static void main(String[] args) {
        int opcao;
        do {
            String entrada = JOptionPane.showInputDialog("1-Jogar\n2-Ranking\n0-Sair");
            if (entrada == null) {
                opcao = 0;
            } else {
                try {
                    opcao = Integer.parseInt(entrada.trim());
                } catch (NumberFormatException e) {
                    opcao = -1;
                }
            }

            switch (opcao) {
                case 1 -> jogarCampeonato();
                case 2 -> exibirRanking();
                case 0 -> JOptionPane.showMessageDialog(null, "Ate a proxima!");
                default -> JOptionPane.showMessageDialog(null, "Opcao invalida");
            }
        } while (opcao != 0);
    }

    private static void exibirRanking() {
        PartidaDAO dao = new PartidaDAO();
        List<Partida> partidas = dao.listar();

        partidas.sort(Comparator.comparingInt(Partida::getPontuacao).reversed());

        int limite = Math.min(5, partidas.size());
        StringBuilder sb = new StringBuilder("RANKING");
        for (int i = 0; i < limite; i++) {
            Partida p = partidas.get(i);
            sb.append("\n")
                    .append(i + 1)
                    .append(". ")
                    .append(p.getJogador())
                    .append(" ")
                    .append(p.getPontuacao())
                    .append(" pontos");
        }

        JOptionPane.showMessageDialog(null, sb.toString());
    }

    private static void jogarCampeonato() {
        String nomeJogador = JOptionPane.showInputDialog("Nome do jogador:");
        if (nomeJogador == null) {
            return;
        }
        nomeJogador = nomeJogador.trim();

        String escolhaTexto = JOptionPane.showInputDialog("Escolha o piloto:\n1-Jason\n2-Lucia");
        if (escolhaTexto == null) {
            return;
        }

        int escolha;
        try {
            escolha = Integer.parseInt(escolhaTexto.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Opcao invalida");
            return;
        }

        String nomePiloto;
        switch (escolha) {
            case 1 -> nomePiloto = "Jason";
            case 2 -> nomePiloto = "Lucia";
            default -> {
                JOptionPane.showMessageDialog(null, "Opcao invalida");
                return;
            }
        }

        Concessionaria concessionaria = new Concessionaria();
        Campeonato campeonato = new Campeonato();
        Random gerador = new Random();

        Carro carroJogador = concessionaria.sortear();
        Piloto jogador = new Piloto(nomePiloto, carroJogador);
        campeonato.inscrever(jogador);

        String[] rivais = {"Raul", "Boobie", "Cal"};
        for (String rival : rivais) {
            campeonato.inscrever(new Piloto(rival, concessionaria.sortear()));
        }

        JOptionPane.showMessageDialog(null, "Seu carro: " + carroJogador);

        int nitrosRestantes = NITROS;

        for (int corrida = 1; corrida <= CORRIDAS; corrida++) {
            String classificacaoAtual = formatarClassificacao(campeonato.getClassificacao());
            String perguntaNitro = "Corrida " + corrida + "/" + CORRIDAS + "\n"
                    + classificacaoAtual
                    + "\nUsar nitro? 1-Sim 2-Nao (restam " + nitrosRestantes + ")";

            String respostaNitro = JOptionPane.showInputDialog(perguntaNitro);
            boolean usarNitro = false;

            if (respostaNitro != null && respostaNitro.trim().equals("1")) {
                if (nitrosRestantes > 0) {
                    nitrosRestantes--;
                    usarNitro = true;
                } else {
                    JOptionPane.showMessageDialog(null, "Sem nitro restante");
                }
            }

            List<Piloto> chegada = campeonato.disputarCorrida(gerador, jogador, usarNitro);
            JOptionPane.showMessageDialog(null, formatarChegada(chegada));
        }

        List<Piloto> classificacaoFinal = campeonato.getClassificacao();
        StringBuilder finalTexto = new StringBuilder(formatarClassificacao(classificacaoFinal));

        int posicaoJogador = classificacaoFinal.indexOf(jogador) + 1;
        if (posicaoJogador == 1) {
            finalTexto.append("\nCampeao de Vice City!");
        } else {
            finalTexto.append("\nPosicao final: ").append(posicaoJogador);
        }

        JOptionPane.showMessageDialog(null, finalTexto.toString());

        Partida partida = Partida.builder()
                .jogador(nomeJogador)
                .pontuacao(jogador.getPontos())
                .build();

        PartidaDAO dao = new PartidaDAO();
        boolean salvou = dao.cadastrar(partida);
        JOptionPane.showMessageDialog(null, salvou ? "Partida salva" : "Erro ao salvar a partida");
    }

    private static String formatarClassificacao(List<Piloto> pilotos) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < pilotos.size(); i++) {
            Piloto p = pilotos.get(i);
            sb.append(i + 1).append(". ").append(p.toString());
            if (i < pilotos.size() - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    private static String formatarChegada(List<Piloto> chegada) {
        StringBuilder sb = new StringBuilder("Chegada");
        for (int i = 0; i < chegada.size(); i++) {
            Piloto p = chegada.get(i);
            sb.append("\n").append(i + 1).append(". ")
                    .append(p.getNome()).append(" ").append(p.getTempo()).append("s");
        }
        return sb.toString();
    }
}