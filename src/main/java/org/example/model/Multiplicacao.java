package org.example.model;

public class Multiplicacao implements Operacao {
    @Override
    public String getName() {
        return "Multiplicação";
    }

    @Override
    public double execute(double firstNumber, double secondNumber) {
        return firstNumber * secondNumber;
    }
}
