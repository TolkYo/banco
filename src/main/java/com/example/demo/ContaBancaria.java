package com.example.demo;

public class ContaBancaria {
    
    private Pessoa titular;
    private double saldo;

    public ContaBancaria(Pessoa titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor){
        saldo += valor;
    }

    public void sacar(double valor){
        if(valor <= saldo){
            saldo -= valor;
        }else{
            System.out.println("Pobre");
        }
    }

    public void ExibirInformacoes(){
        System.out.println("Titular: " + titular.getNome());
        System.out.println("Idade: " + titular.getIdade());
        System.out.println("Saldo Atual: R$" + saldo);
    }
}
