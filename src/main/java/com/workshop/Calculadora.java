package com.workshop;

public class Calculadora {

    private static final double DESCONTO_MAIOR_QUE_CEM = 0.9;
    private static final double LIMITE_DESCONTO = 100.0;

    private int x;

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public double calcularDesconto(double valor) {
        if (valor > LIMITE_DESCONTO) {
            return valor * DESCONTO_MAIOR_QUE_CEM;
        } else {
            return valor;
        }
    }
}