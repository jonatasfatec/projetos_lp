package br.com.amigopet.main;

import java.util.List;

import br.com.amigopet.dao.AgendamentoCastracaoDAO;
import br.com.amigopet.model.AgendamentoCastracao;

public class TesteAgendamentoCastracaoDAO {

    public static void main(String[] args) {

        try {
            AgendamentoCastracaoDAO dao = new AgendamentoCastracaoDAO();

            // ==========================
            // 1) TESTAR INSERÇÃO
            // ==========================
            AgendamentoCastracao ag = new AgendamentoCastracao();
            ag.setIdPessoa(1);                 // use um id_pessoa que exista no banco
            ag.setNomeAnimal("Bolinha");
            ag.setEspecie("Cachorro");
            ag.setIdade(3);
            ag.setPeso(10.5);
            ag.setDataAgendada("2025-03-20");  // formato yyyy-MM-dd
            ag.setStatus("PENDENTE");

            dao.inserir(ag);
            System.out.println(">>> Inserção concluída.\n");

            // ==========================
            // 2) TESTAR LISTAGEM
            // ==========================
            List<AgendamentoCastracao> lista = dao.listarTodos();

            System.out.println(">>> Agendamentos cadastrados:");
            for (AgendamentoCastracao a : lista) {
                System.out.println(
                        "ID: " + a.getId() +
                        " | Pessoa: " + a.getIdPessoa() +
                        " | Animal: " + a.getNomeAnimal() +
                        " | Data: " + a.getDataAgendada() +
                        " | Status: " + a.getStatus()
                );
            }

            // ==========================
            // 3) TESTAR ATUALIZAÇÃO DE STATUS
            // ==========================
            if (!lista.isEmpty()) {
                AgendamentoCastracao primeiro = lista.get(0);
                int id = primeiro.getId();

                dao.atualizarStatus(id, "CONFIRMADO");
                System.out.println("\n>>> Status do agendamento ID " + id + " atualizado para CONFIRMADO.");
            } else {
                System.out.println("\n>>> Nenhum agendamento encontrado para atualizar.");
            }

        } catch (Exception e) {
            System.out.println("Erro no teste: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
