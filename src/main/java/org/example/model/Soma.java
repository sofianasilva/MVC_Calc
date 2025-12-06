package org.example.model;

public class Soma implements Operacao {
    @Override
    public String getName() {
        return "Soma";
    }

    @Override
    public double execute(double firstNumber, double secondNumber) {
        return firstNumber + secondNumber;
    }
}
