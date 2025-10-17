package br.com.seuusuario.banco.app;


import br.com.seuusuario.banco.modelo.*;
import br.com.seuusuario.banco.tributacao.*;


public class Main {
    public static void main(String[] args) {
        System.out.println("=== Sistema Bancário === ");


                Cliente cliente = new Cliente("Ana Silva", "123.456.789-00");
        Conta corrente = new ContaCorrente("0001", "12345-6", 1000.00);
        Conta poupanca = new ContaPoupanca("0001", "65432-1", 500.00);
        cliente.adicionarConta(corrente);
        cliente.adicionarConta(poupanca);


        exibirContas(cliente);


        System.out.println(" > Depósito de R$ 200,00 na Poupança");
                poupanca.depositar(200.0);
        exibirContas(cliente);


        System.out.println(" > Saque de R$ 100,00 na Corrente (taxa R$ 0,50)");
        boolean saqueOk = corrente.sacar(100.0);
        System.out.println("Saque realizado? " + saqueOk);
        exibirContas(cliente);



        System.out.println(" > Transferência de R$ 250,00 da Corrente para a Poupança");
        boolean transfOk = corrente.transferir(250.0, poupanca);
        System.out.println("Transferência realizada? " + transfOk);
        exibirContas(cliente);



        System.out.println(" === Cálculo de Impostos (somente ContaCorrente é tributável) ===");
                CalculadorDeImpostos calc = new CalculadorDeImpostos();
        if (corrente instanceof Tributavel t) {
            calc.registrar(t);
        }
        System.out.printf("Total de impostos acumulado: R$ %.2f ", calc.getTotal());


                System.out.println(" === Fim da simulação ===");
    }


    private static void exibirContas(Cliente cliente) {
        System.out.println(" Contas de " + cliente.getNome() + ":");
        for (Conta c : cliente.getContas()) {
            System.out.println(" - " + c);
        }
    }
}