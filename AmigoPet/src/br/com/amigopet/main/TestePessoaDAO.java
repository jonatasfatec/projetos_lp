package br.com.amigopet.main;

import br.com.amigopet.dao.PessoaDAO;
import br.com.amigopet.model.Pessoa;

public class TestePessoaDAO {

    public static void main(String[] args) {

        try {

            // TESTE 1 → Inserir pessoa
            Pessoa p = new Pessoa();
            p.setNome("Maria da Silva");
            p.setCpf("123.456.789-00");
            p.setTelefone("11 99999-0000");
            p.setEmail("maria@teste.com");
            p.setEndereco("Rua A, 123");
            p.setSenha("1234");
            p.setTipoUsuario("CIDADAO");

            PessoaDAO dao = new PessoaDAO();
            dao.inserir(p);

            // TESTE 2 → Login
            Pessoa resultado = dao.login("maria@teste.com", "1234");

            if (resultado != null) {
                System.out.println("Login bem-sucedido! Usuário: " + resultado.getNome());
            } else {
                System.out.println("Falha no login.");
            }

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
