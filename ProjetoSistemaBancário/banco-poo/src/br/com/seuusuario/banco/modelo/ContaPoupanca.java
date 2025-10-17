package br.com.seuusuario.banco.modelo;

public class ContaPoupanca extends Conta {
    public ContaPoupanca(String agencia, String numero, double saldoInicial) {
        super(agencia, numero, saldoInicial);
    }


    @Override
    public boolean sacar(double valor) {
        if (valor <= 0) return false;
        if (getSaldo() >= valor) {
            debitar(valor); // sem taxa
            return true;
        }
        return false;
    }
}