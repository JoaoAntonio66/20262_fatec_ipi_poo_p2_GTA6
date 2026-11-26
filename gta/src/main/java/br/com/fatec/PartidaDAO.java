package br.com.fatec;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PartidaDAO {

    public boolean cadastrar(Partida p) {
        String sql = "INSERT INTO tb_partida (jogador, pontuacao) VALUES (?, ?)";
        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            if (conn == null) {
                return false;
            }
            stmt.setString(1, p.getJogador());
            stmt.setInt(2, p.getPontuacao());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Partida> listar() {
        List<Partida> partidas = new ArrayList<>();
        String sql = "SELECT codigo, jogador, pontuacao FROM tb_partida";
        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (conn == null) {
                return partidas;
            }
            while (rs.next()) {
                Partida partida = Partida.builder()
                        .codigo(rs.getInt("codigo"))
                        .jogador(rs.getString("jogador"))
                        .pontuacao(rs.getInt("pontuacao"))
                        .build();
                partidas.add(partida);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return partidas;
    }
}