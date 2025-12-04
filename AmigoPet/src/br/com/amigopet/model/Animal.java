package br.com.amigopet.model;

public class Animal {

    private int id;
    private String nome;
    private String especie;         // Cachorro / Gato
    private String sexo;            // Macho / Femea
    private String porte;           // Pequeno / Medio / Grande
    private int idadeAproximada;
    private String descricao;
    private String status;          // DISPONIVEL / ADOTADO

    public Animal() {
    }

    public Animal(int id, String nome, String especie, String sexo, String porte,
                  int idadeAproximada, String descricao, String status) {
        this.id = id;
        this.nome = nome;
        this.especie = especie;
        this.sexo = sexo;
        this.porte = porte;
        this.idadeAproximada = idadeAproximada;
        this.descricao = descricao;
        this.status = status;
    }

    // Getters e setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getPorte() {
        return porte;
    }

    public void setPorte(String porte) {
        this.porte = porte;
    }

    public int getIdadeAproximada() {
        return idadeAproximada;
    }

    public void setIdadeAproximada(int idadeAproximada) {
        this.idadeAproximada = idadeAproximada;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
