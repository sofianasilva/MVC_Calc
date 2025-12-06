package org.example.model;

public class Potencia implements Operacao {
    @Override
    public String getName() {
        return "Potência";
    }

    @Override
    public double execute(double base, double exponent) {
        return Math.pow(base, exponent);
    }
}