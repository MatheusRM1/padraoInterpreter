package org.interpreter;

public class Imposto {

    public static String formula = "valor * aliquota / 100 + taxa";

    public static double calcular(double valor, double aliquota, double taxa) {
        String expressao;
        expressao = formula.replace("valor", Double.toString(valor));
        expressao = expressao.replace("aliquota", Double.toString(aliquota));
        expressao = expressao.replace("taxa", Double.toString(taxa));

        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);
        return interpretador.interpretar();
    }
}