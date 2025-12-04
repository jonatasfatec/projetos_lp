package br.com.amigopet.main;

import java.sql.Connection;
import java.sql.SQLException;

import br.com.amigopet.dao.ConexaoBD;

public class TesteConexao {

    public static void main(String[] args) {
        try (Connection conn = ConexaoBD.getConnection()) {
            if (conn != null) {
                System.out.println("Conexão realizada com sucesso!");
            }
        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
