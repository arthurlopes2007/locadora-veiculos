package br.com.fiap.locadora.view;
import br.com.fiap.locadora.model.Cliente;
import br.com.fiap.locadora.model.Locacao;
import br.com.fiap.locadora.model.Veiculo;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Cadastro do veículo
        System.out.println("=== Cadastro do Veículo ===");

        System.out.print("Modelo: ");
        String modelo = sc.nextLine();

        System.out.print("Placa: ");
        String placa = sc.nextLine();

        Veiculo veiculo = new Veiculo(modelo, placa);

        // Cadastro do cliente
        System.out.println("\n=== Cadastro do Cliente ===");

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        Cliente cliente = new Cliente(nome, cpf);

        // Criando locação
        Locacao locacao = new Locacao(cliente, veiculo);

        // Iniciando locação
        System.out.println("\n=== Iniciando Locação ===");

        locacao.iniciarLocacao();

        // Exibindo informações
        System.out.println("\n=== Informações ===");

        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Veículo: " + veiculo.getModelo());
        System.out.println("Locação ativa: " + locacao.isAtiva());

        // Finalizando locação
        System.out.println("\n=== Finalizando Locação ===");

        locacao.finalizarLocacao();

        sc.close();
    }
}