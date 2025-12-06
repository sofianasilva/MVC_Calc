package org.example.view;

import org.example.controller.CalculadoraController;
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        CalculadoraController controller = new CalculadoraController();
        
        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                showMenu(controller);
                
                int choice = input.nextInt();
                if (choice == 0) {
                    System.out.println("Saindo...");
                    break;
                }

                System.out.print("Digite o primeiro número: ");
                double firstNumber = input.nextDouble();
                
                System.out.print("Digite o segundo número: ");
                double secondNumber = input.nextDouble();

                try {
                    double result = controller.executeOperation(choice, firstNumber, secondNumber);
                    System.out.println("Resultado: " + result);
                } catch (Exception e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            }
        }
    }
    
    private static void showMenu(CalculadoraController controller) {
        System.out.println("\nEscolha uma operação:");
        controller.listOperations();
        System.out.println("0 - Sair");
    }
}
