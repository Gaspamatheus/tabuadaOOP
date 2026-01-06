package com.tabuada;

import java.util.Scanner;

public class InputUtils {

    private InputUtils() {
        //impede criar objeto dessa classe (apenas utilitaria)
    }

    public static int lerInt(Scanner scanner) {
        while(!scanner.hasNextInt()){
            System.out.println("Isso não é número inteiro, digite um número inteiro: ");
            scanner.next(); //descarte do numero errado
        }
        return scanner.nextInt();
    }
}
