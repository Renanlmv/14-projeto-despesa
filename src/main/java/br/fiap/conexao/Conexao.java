package br.fiap.conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    private final static String URL = "jdbc:oracle:thin:@:1521:";
    private final static String USER = "";
    private final static String PASSWORD = "";

    // private para o usuário não gerar um objeto do tipo Conexao
    private Conexao(){}

    public static Connection conectar() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }
        catch (SQLException e) {
            System.out.println("Erro ao conectar no banco:\n " + e);
        }
        return null;
    }
}
