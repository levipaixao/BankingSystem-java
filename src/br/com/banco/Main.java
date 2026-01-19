package br.com.banco;

import br.com.banco.service.OperacoesService;
import br.com.banco.model.Conta;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        List<Conta> existente = new ArrayList<>();
        OperacoesService operacoesService = new OperacoesService();

        System.out.println("=== Cadastro ===");
        System.out.println("Quantas pessoas vão ser cadastradas? ");
        int pessoas = input.nextInt();
        for (int c = 0; c< pessoas; c++) {
            System.out.println("Nome do proprietario: ");
                String nome = input.nextLine();
                input.nextLine();
            System.out.println("Numero da Conta: ");
                int numeroConta = input.nextInt();

                    // servindo para filtra para que nao seja digitado o mesmo numero da conta
                    while (hasNumeroConta(existente, numeroConta)) {
                        System.out.println("Numero de conta existente, tente novamente ");
                        numeroConta = input.nextInt();
                    }

            System.out.println("Saldo: ");
                double saldo = input.nextDouble();

            Conta conta = new Conta(nome, numeroConta, saldo);
            operacoesService.guardar(conta);
            existente.add(conta);
        }
        operacoesService.listar().forEach(System.out::println);

        System.out.println("Qual das contas vc quer operar? ");
            int numeroConta = input.nextInt();

            // servindo para que seja digitado o mesmo numero da conta
        while (!hasNumeroConta(existente, numeroConta)) {
            System.out.println("Numero de conta inexistente, tente novamente ");
            numeroConta = input.nextInt();
        }
        operacoesService.menu();

    }
    //serve para filtrar caso seja inserido o mesmo numero da conta
    private static boolean hasNumeroConta(List<Conta> existente, int numeroConta){
        return existente.stream().anyMatch(x -> x.getNumeroConta().equals(numeroConta));
    }
}
