package br.com.seuusuario.banco.modelo;


public abstract class Conta {
    private final String agencia;
    private final String numero;
    private double saldo;


    public Conta(String agencia, String numero, double saldoInicial) {
        if (agencia == null || agencia.isBlank()) throw new IllegalArgumentException("Agência inválida");
        if (numero == null || numero.isBlank()) throw new IllegalArgumentException("Número inválido");
        if (saldoInicial < 0) throw new IllegalArgumentException("Saldo inicial não pode ser negativo");
        this.agencia = agencia;
        this.numero = numero;
        this.saldo = saldoInicial;
    }


    public String getAgencia() { return agencia; }
    public String getNumero() { return numero; }
    public double getSaldo() { return saldo; }


    protected void creditar(double valor) { // aumenta saldo (uso interno/subclasses)
        this.saldo += valor;
    }


    protected void debitar(double valor) { // diminui saldo (uso interno/subclasses)
        this.saldo -= valor;
    }


    public boolean depositar(double valor) {
        if (valor <= 0) return false;
        creditar(valor);
        return true;
    }



    public abstract boolean sacar(double valor);


    public boolean transferir(double valor, Conta destino) {
        if (destino == null) throw new IllegalArgumentException("Conta de destino obrigatória");
        if (this == destino) return false;
        if (this.sacar(valor)) {
            destino.depositar(valor);
            return true;
        }
        return false;
    }


    @Override
    public String toString() {
        return getClass().getSimpleName() + " {agencia='" + agencia + "', numero='" + numero + "', saldo=" + String.format("%.2f", saldo) + "}";
    }
}

