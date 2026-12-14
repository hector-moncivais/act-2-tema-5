package com.eddy.main;

import java.util.Scanner;

public class contarnumerospareseimpares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[10];
        int pares = 0;
        int impares = 0;

        System.out.println("Ingresa 10 números enteros:");

        // 1. Leer y guardar los números en el arreglo
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        // 2. Recorrer el arreglo y contar
        for (int i = 0; i < 10; i++) {
            if (numeros[i] % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }

        // 3. Mostrar resultados
        System.out.println("\n--- Resultados ---");
        System.out.println("Números pares: " + pares);
        System.out.println("Números impares: " + impares);

        sc.close();
    }
}
