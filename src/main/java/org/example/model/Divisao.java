package org.example.model;

public class Divisao implements Operacao {
    @Override
    public String getName() {
        return "Divisão";
    }

    @Override
    public double execute(double firstNumber, double secondNumber) {
        if (secondNumber == 0) {
            throw new ArithmeticException("Não é possível dividir por zero!");
        }
        return firstNumber / secondNumber;
    }
}
