package br.com.seuusuario.banco.tributacao;


public class CalculadorDeImpostos {
    private double total;


    public double registrar(Tributavel t) {
        double imposto = t.getValorImposto();
        total += imposto;
        System.out.printf("Imposto calculado: R$ %.2f ", imposto);
        return imposto;
    }


    public double getTotal() { return total; }
}