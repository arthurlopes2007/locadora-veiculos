package br.com.fiap.locadora.model;

public class Locacao {

    // Atributos
    private Cliente cliente;
    private Veiculo veiculo;
    private boolean ativa;

    // Construtor
    public Locacao(Cliente cliente, Veiculo veiculo) {
        this.cliente = cliente;
        this.veiculo = veiculo;
        this.ativa = false;
    }

    // Métodos
    public boolean iniciarLocacao() {

        // Verifica se o veículo está disponível
        if (!veiculo.verificarDisponibilidade()) {
            System.out.println("Veículo indisponível.");
            return false;
        }

        // Verifica se o cliente já possui veículo alugado
        if (cliente.isTemVeiculoAlugado()) {
            System.out.println("Cliente já possui um veículo alugado.");
            return false;
        }

        // Realiza locação
        veiculo.alugar();
        cliente.alugarVeiculo();
        ativa = true;

        System.out.println("Locação iniciada com sucesso.");
        return true;
    }

    public void finalizarLocacao() {

        if (ativa) {

            veiculo.devolver();
            cliente.devolverVeiculo();
            ativa = false;

            System.out.println("Locação finalizada.");
        } else {
            System.out.println("Não existe locação ativa.");
        }
    }

    // Getters
    public Cliente getCliente() {
        return cliente;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public boolean isAtiva() {
        return ativa;
    }
}