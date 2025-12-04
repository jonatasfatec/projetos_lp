package br.com.amigopet.main;

import java.util.List;

import br.com.amigopet.dao.AnimalDAO;
import br.com.amigopet.model.Animal;

public class TesteAnimalDAO {

    public static void main(String[] args) {

        try {
            AnimalDAO dao = new AnimalDAO();

            // TESTE 1 → Inserir animal
            Animal a = new Animal();
            a.setNome("Rex");
            a.setEspecie("Cachorro");
            a.setSexo("Macho");
            a.setPorte("Médio");
            a.setIdadeAproximada(3);
            a.setDescricao("Muito dócil, encontrado na rua.");
            a.setStatus("DISPONIVEL");

            dao.inserir(a);

            // TESTE 2 → Listar
            List<Animal> lista = dao.listarTodos();
            System.out.println("Animais cadastrados:");
            for (Animal ani : lista) {
                System.out.println(ani.getId() + " - " + ani.getNome());
            }

            // TESTE 3 → Buscar por ID
            Animal buscado = dao.buscarPorId(1);
            if (buscado != null) {
                System.out.println("Animal encontrado: " + buscado.getNome());
            } else {
                System.out.println("Animal não encontrado");
            }

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
