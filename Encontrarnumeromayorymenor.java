package com.eddy.main;

import java.util.Scanner;

public class Encontrarnumeromayorymenor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[8];

        System.out.println("Ingresa 8 números enteros:");

        // 1. Leer y guardar los números en el arreglo
        for (int i = 0; i < 8; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        // 2. Suponemos que el primero es el mayor y el menor
        int mayor = numeros[0];
        int menor = numeros[0];

        // 3. Recorrer el arreglo desde el segundo número para comparar
        for (int i = 1; i < 8; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        // 4. Mostrar resultados
        System.out.println("\n--- Resultados ---");
        System.out.println("El número mayor es: " + mayor);
        System.out.println("El número menor es: " + menor);

        sc.close();
    }
}