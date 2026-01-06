package com.tabuada;

public class TabuadaService {

    private TabuadaService() {
        //utilitario
    }

    private static int ajustarLimite (int limite){
        if (limite < 0){
            System.out.println("não pode usar limite negativo, vamos subtituir por 10");
            return 10;
        }
        return limite;
    }

    public static void tabuadaFor(int numero, int limite) {
        limite = ajustarLimite(limite);
        System.out.println("\nTabuada do " + numero + " até " + limite + " (FOR):");

        for(int i = 0; i <= limite; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
    }

    public static void tabuadaWhile(int numero, int limite) {
        limite = ajustarLimite(limite);
        System.out.println("\nTabuada do " + numero + " até " + limite + " (WHILE):");

        int i = 0;
        while (i <= limite){
            System.out.println(numero + " x " + " = " + (numero * i));
            i++;
        }
    }

    public static void tabuadaDoWhile(int numero, int limite) {
        limite = ajustarLimite(limite);
        System.out.println("\nTabuada do " + numero + " até " + limite + " (DO WHILE):");

        int i = 0;

        do{
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i++;
        }while(i <= limite);
    }
}
