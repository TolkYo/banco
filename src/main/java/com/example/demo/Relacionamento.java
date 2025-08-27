package com.example.demo;

public class Relacionamento {
    public static void main(String[] args){
        Pessoa Matheus = new Pessoa("Matheus", 20);

        ContaBancaria ContaMatheus = new ContaBancaria(Matheus, 1500); 

        ContaMatheus.depositar(1000);
        ContaMatheus.sacar(3000);
        ContaMatheus.ExibirInformacoes();
    }
}
