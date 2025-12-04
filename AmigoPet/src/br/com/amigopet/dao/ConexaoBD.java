package br.com.amigopet.dao;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexaoBD {

    private static final String CONFIG_FILE = "config.properties";

    public static Connection getConnection() throws SQLException {
        Properties props = new Properties();

        try {
            FileInputStream fis = new FileInputStream(CONFIG_FILE); // lê o arquivo externo
            props.load(fis);

            String url = props.getProperty("db.url");
            String user = props.getProperty("db.user");
            String password = props.getProperty("db.password");

            return DriverManager.getConnection(url, user, password);

        } catch (IOException e) {
            throw new SQLException("Erro ao carregar o arquivo config.properties: " + e.getMessage());
        }
    }
}
