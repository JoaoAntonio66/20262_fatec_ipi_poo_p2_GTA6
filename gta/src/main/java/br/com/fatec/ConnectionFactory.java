package br.com.fatec;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    private static String usuario = "root";
    private static String senha = "#Bossini666";
    private static String host = "localhost";
    private static String porta = "3306";
    private static String db = "db_gta";

    public static Connection obterConexao() {
        String url = "jdbc:mysql://" + host + ":" + porta + "/" + db
                + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
        try {
            return DriverManager.getConnection(url, usuario, senha);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void main(String[] args) {
        try (Connection conexao = obterConexao()) {
            System.out.println("Conexao obtida: " + conexao);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}