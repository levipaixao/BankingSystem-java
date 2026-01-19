package br.com.banco.service;

import br.com.banco.Main;
import br.com.banco.model.Conta;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.Callable;

public class OperacoesService {

   private List<Conta> contas = new ArrayList<>();

    public Conta buscar (Integer numeroConta){
       return contas.stream().filter(c -> c.getNumeroConta().equals(numeroConta)).findFirst().orElse(null);
    }

    public Double deposito ( Double saldo, Double deposito){
        return saldo + deposito;
    }

    public Double sacar (Double saldo, Double saque){
        return saldo - saque;
    }

    public void guardar(Conta conta){
        contas.add(conta);
    }

    public List<Conta> listar (){
        return contas;
    }

    public void menu(){
        Scanner input = new Scanner(System.in);
        Conta saldo = new Conta();
        int opcao = 0;

        do {
        System.out.println("=== Menu ===");
        System.out.println();

        System.out.println("[1] Depositar ");
        System.out.println("[2] saque ");
        System.out.println("[3] consultar saldo ");
        System.out.println("[4] listar contas ");
        System.out.println("[5] sair do sistema ");
            opcao = input.nextInt();


            switch (opcao) {
                case 1:
                    System.out.println("Valor a depositar: ");
                    double deposito = input.nextDouble();
                    input.nextLine();
                    double novoSaldo = deposito(saldo.getSaldo(), deposito);
                    saldo.setSaldo(novoSaldo);
                    System.out.println("Deposito feito com sucesso, seu novo saldo: " + novoSaldo);
                    break;
                case 2:
                    System.out.println("Valor do saque: ");
                    double saque = input.nextDouble();
                    input.nextLine();
                    double saldoSaque = sacar(saldo.getSaldo(), saque);
                    saldo.setSaldo(saldoSaque);
                    System.out.println("Saque feito com sucesso, seu novo saldo: " + saldoSaque);
                    break;
                case 3:
                    System.out.println("Seu saldo: " + saldo.getSaldo());
                    break;
                case 4:
                    System.out.println(" ===lista das contas === ");
                        listar().forEach(System.out::println);
                        break;
                case 5:
                    System.out.println("Fechando menu...");
                    input.close();
                    break;
                default:
                    System.out.println("Numero invalido, tente novamente! ");
                    break;
            }
        } while (opcao != 5);
    }
}
