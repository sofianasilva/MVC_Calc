package org.example.model;

public class Subtracao implements Operacao {
    @Override
    public String getName() {
        return "Subtração";
    }

    @Override
    public double execute(double firstNumber, double secondNumber) {
        return firstNumber - secondNumber;
    }
}
