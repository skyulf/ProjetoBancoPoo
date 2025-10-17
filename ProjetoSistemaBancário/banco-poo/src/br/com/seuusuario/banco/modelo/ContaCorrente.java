package br.com.seuusuario.banco.modelo;

import br.com.seuusuario.banco.tributacao.Tributavel;


public class ContaCorrente extends Conta implements Tributavel {
    private static final double TAXA_SAQUE_FIXA = 0.50; // taxa por operação de saque


    public ContaCorrente(String agencia, String numero, double saldoInicial) {
        super(agencia, numero, saldoInicial);
    }


    @Override
    public boolean sacar(double valor) {
        if (valor <= 0) return false;
        double total = valor + TAXA_SAQUE_FIXA;
        if (getSaldo() >= total) {
            debitar(total);
            return true;
        }
        return false;
    }


    @Override
    public double getValorImposto() {
        return getSaldo() * 0.01;
    }
}