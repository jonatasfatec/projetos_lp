package br.com.amigopet.model;

public class AgendamentoCastracao {

    private int id;
    private int idPessoa;         // FK para Pessoa
    private String nomeAnimal;
    private String especie;       // Cachorro / Gato
    private int idade;
    private double peso;
    private String dataAgendada;  // ex.: "2025-03-15"
    private String status;        // PENDENTE / CONFIRMADO / REALIZADO / CANCELADO

    public AgendamentoCastracao() {
    }

    public AgendamentoCastracao(int id, int idPessoa, String nomeAnimal,
                                String especie, int idade, double peso,
                                String dataAgendada, String status) {
        this.id = id;
        this.idPessoa = idPessoa;
        this.nomeAnimal = nomeAnimal;
        this.especie = especie;
        this.idade = idade;
        this.peso = peso;
        this.dataAgendada = dataAgendada;
        this.status = status;
    }

    // Getters e setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdPessoa() {
        return idPessoa;
    }

    public void setIdPessoa(int idPessoa) {
        this.idPessoa = idPessoa;
    }

    public String getNomeAnimal() {
        return nomeAnimal;
    }

    public void setNomeAnimal(String nomeAnimal) {
        this.nomeAnimal = nomeAnimal;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getDataAgendada() {
        return dataAgendada;
    }

    public void setDataAgendada(String dataAgendada) {
        this.dataAgendada = dataAgendada;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
