package br.com.fiap.locadora.model;

public class Veiculo {

    // Atributos
    private String modelo;
    private String placa;
    private boolean disponivel;

    // Construtor
    public Veiculo(String modelo, String placa) {
        this.modelo = modelo;
        this.placa = placa;
        this.disponivel = true;
    }

    // Métodos
    public void alugar() {
        disponivel = false;
    }

    public void devolver() {
        disponivel = true;
    }

    public boolean verificarDisponibilidade() {
        return disponivel;
    }

    // Getters e Setters
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public boolean isDisponivel() {
        return disponivel;
    }
}