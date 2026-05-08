package br.com.fiap.locadora.model;

public class Cliente {

    // Atributos
    private String nome;
    private String cpf;
    private boolean temVeiculoAlugado;

    // Construtor
    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.temVeiculoAlugado = false;
    }

    // Métodos
    public void alugarVeiculo() {
        temVeiculoAlugado = true;
    }

    public void devolverVeiculo() {
        temVeiculoAlugado = false;
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public boolean isTemVeiculoAlugado() {
        return temVeiculoAlugado;
    }
}