package br.com.fabrica.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Abre conexões JDBC com o banco MySQL. */
public class Conexao {

    private static final String URL =
        "jdbc:mysql://localhost:3306/fabrica_chocolate?serverTimezone=UTC";

    private static final String USUARIO =
        System.getenv().getOrDefault("DB_USER", "root");

    private static final String SENHA =
        System.getenv().getOrDefault("DB_PASSWORD", "");

    private Conexao() { }

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}