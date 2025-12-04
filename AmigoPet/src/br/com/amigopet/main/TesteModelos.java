package br.com.amigopet.main;

import br.com.amigopet.model.Pessoa;
import br.com.amigopet.model.Animal;
import br.com.amigopet.model.InteresseAdocao;
import br.com.amigopet.model.AgendamentoCastracao;

public class TesteModelos {

    public static void main(String[] args) {

        // Testando Pessoa
        Pessoa p = new Pessoa();
        p.setId(1);
        p.setNome("Maria");
        p.setCpf("123.456.789-00");
        p.setEmail("maria@email.com");

        System.out.println("Pessoa criada: " + p.getNome());


        // Testando Animal
        Animal a = new Animal();
        a.setId(10);
        a.setNome("Rex");
        a.setEspecie("Cachorro");

        System.out.println("Animal criado: " + a.getNome());


        // Testando InteresseAdocao
        InteresseAdocao i = new InteresseAdocao();
        i.setIdPessoa(1);
        i.setIdAnimal(10);
        i.setStatus("PENDENTE");

        System.out.println("Interesse criado: " + i.getStatus());


        // Testando Agendamento de Castração
        AgendamentoCastracao ag = new AgendamentoCastracao();
        ag.setNomeAnimal("Bolinha");
        ag.setEspecie("Gato");
        ag.setDataAgendada("2025-03-15");

        System.out.println("Agendamento criado: " + ag.getNomeAnimal());
    }
}
