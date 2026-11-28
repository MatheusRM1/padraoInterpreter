package org.interpreter;

public class Contribuinte {

    private double valorOperacao;
    private double aliquota;
    private double taxaAdicional;

    public double getValorOperacao() {
        return valorOperacao;
    }

    public void setValorOperacao(double valorOperacao) {
        this.valorOperacao = valorOperacao;
    }

    public double getAliquota() {
        return aliquota;
    }

    public void setAliquota(double aliquota) {
        this.aliquota = aliquota;
    }

    public double getTaxaAdicional() {
        return taxaAdicional;
    }

    public void setTaxaAdicional(double taxaAdicional) {
        this.taxaAdicional = taxaAdicional;
    }

    public double calcularImposto() {
        return Imposto.calcular(this.valorOperacao, this.aliquota, this.taxaAdicional);
    }
}