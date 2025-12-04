package br.com.amigopet.model;

public class InteresseAdocao {

    private int id;
    private int idPessoa;      // FK para Pessoa
    private int idAnimal;      // FK para Animal
    private String dataInteresse; // pode ser "2025-03-10" por exemplo
    private String observacao;
    private String status;     // PENDENTE / CONCLUIDA / CANCELADA

    public InteresseAdocao() {
    }

    public InteresseAdocao(int id, int idPessoa, int idAnimal,
                           String dataInteresse, String observacao, String status) {
        this.id = id;
        this.idPessoa = idPessoa;
        this.idAnimal = idAnimal;
        this.dataInteresse = dataInteresse;
        this.observacao = observacao;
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

    public int getIdAnimal() {
        return idAnimal;
    }

    public void setIdAnimal(int idAnimal) {
        this.idAnimal = idAnimal;
    }

    public String getDataInteresse() {
        return dataInteresse;
    }

    public void setDataInteresse(String dataInteresse) {
        this.dataInteresse = dataInteresse;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
