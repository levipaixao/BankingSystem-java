package br.com.banco.model;

public class Conta {

    private Integer numeroConta;
    private String nome;
    private Double saldo = 0.00;

    public Conta (){
    }
    public Conta(String nome, Integer numeroConta, Double saldo){
        this.nome = nome;
        this.numeroConta = numeroConta;
        this.saldo = saldo;
    }

    public Conta (String nome, Integer numeroConta){
        this.nome = nome;
        this.numeroConta = numeroConta;
    }

    public String getNome() {
        return nome;
    }

    public Integer getNumeroConta(){
        return numeroConta;
    }

    public void setNumeroConta(Integer numeroConta) {
        this.numeroConta = numeroConta;
    }

    public Double getSaldo(){
        return saldo;
    }

    public void setSaldo(Double saldo){
        this.saldo = saldo;
    }

    @Override
    public String toString() {
        return "Contas cadastradas: " + nome + numeroConta;
    }
}
