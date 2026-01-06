package com.tabuada;

import java.util.Scanner;

public class app {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do{
            /*mostraMenu();*/
            System.out.println("===== MENU TABUADA =====");
            System.out.println("1 - Tabuada com FOR");
            System.out.println("2 - Tabuada com WHILE");
            System.out.println("3 - Tabuada com DO WHILE");
            System.out.println("0 - Sair");
            System.out.println("===========================");

            System.out.println("Escolha uma opção: ");

            opcao = InputUtils.lerInt(scanner);

            if(opcao == 0) {
                System.out.println("Saindo...");
                break;
            }
            System.out.println("Digite o número da tabuada: ");
            int numero = InputUtils.lerInt(scanner);

            System.out.println("Digite o limite (até onde vai): ");
            int limite = InputUtils.lerInt(scanner);

            switch (opcao){
                case 1 -> TabuadaService.tabuadaFor(numero,limite);
                case 2 -> TabuadaService.tabuadaWhile(numero, limite);
                case 3 -> TabuadaService.tabuadaDoWhile(numero, limite);
                default -> System.out.println("Opção inválida! Escolhe certo aí");
            }

            System.out.println(); //espaçamento
        } while(true);

        scanner.close();
    }
}
