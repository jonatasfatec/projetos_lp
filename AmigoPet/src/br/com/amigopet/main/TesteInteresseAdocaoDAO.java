package br.com.amigopet.main;

import java.sql.SQLException;
import java.util.List;

import br.com.amigopet.dao.InteresseAdocaoDAO;
import br.com.amigopet.model.InteresseAdocao;

public class TesteInteresseAdocaoDAO {

    public static void main(String[] args) {

        InteresseAdocaoDAO dao = new InteresseAdocaoDAO();

        try {
            // =============================================
            // 1) TESTAR INSERÇÃO
            // =============================================
            InteresseAdocao i = new InteresseAdocao();
            i.setIdPessoa(1);                // coloque um ID existente na tabela pessoa
            i.setIdAnimal(1);                // coloque um ID válido da tabela animal
            i.setDataInteresse("2025-02-02"); // formato yyyy-MM-dd
            i.setObservacao("Interessado no animal para adoção.");
            i.setStatus("PENDENTE");

            dao.inserir(i);
            System.out.println("\n>>> Inserção concluída!\n");


            // =============================================
            // 2) TESTAR LISTAR TODOS
            // =============================================
            System.out.println(">>> Lista de todos os interesses:");
            List<InteresseAdocao> lista = dao.listarTodos();

            for (InteresseAdocao x : lista) {
                System.out.println(
                    "ID: " + x.getId() +
                    " | Pessoa: " + x.getIdPessoa() +
                    " | Animal: " + x.getIdAnimal() +
                    " | Data: " + x.getDataInteresse() +
                    " | Status: " + x.getStatus()
                );
            }


            // =============================================
            // 3) TESTAR LISTAR POR PESSOA
            // =============================================
            System.out.println("\n>>> Interesses da pessoa ID=1:");

            List<InteresseAdocao> listaPessoa = dao.listarPorPessoa(1);

            for (InteresseAdocao x : listaPessoa) {
                System.out.println(
                    "ID: " + x.getId() +
                    " | Animal: " + x.getIdAnimal() +
                    " | Data: " + x.getDataInteresse() +
                    " | Status: " + x.getStatus()
                );
            }

        } catch (SQLException e) {
            System.err.println("Erro no teste: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
