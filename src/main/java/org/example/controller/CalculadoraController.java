package org.example.controller;

import org.example.model.Operacao;
import org.reflections.Reflections;

import java.util.*;

public class CalculadoraController {
    private final Map<Integer, Operacao> operations = new HashMap<>();

    public CalculadoraController() {
        loadOperations();
    }

    private void loadOperations() {
        Reflections reflections = new Reflections("org.example.model");
        Set<Class<? extends Operacao>> operationClasses = reflections.getSubTypesOf(Operacao.class);

        int menuIndex = 1;
        for (Class<? extends Operacao> operationClass : operationClasses) {
            try {
                Operacao operation = operationClass.getDeclaredConstructor().newInstance();
                operations.put(menuIndex++, operation);
            } catch (Exception e) {
                System.err.println("Erro ao carregar operação: " + operationClass.getSimpleName());
            }
        }
    }

    public void listOperations() {
        operations.forEach((index, operation) -> 
            System.out.println(index + " - " + operation.getName()));
    }

    public double executeOperation(int choice, double firstNumber, double secondNumber) {
        Operacao operation = operations.get(choice);
        if (operation == null) {
            throw new IllegalArgumentException("Operação inválida!");
        }
        return operation.execute(firstNumber, secondNumber);
    }
}
