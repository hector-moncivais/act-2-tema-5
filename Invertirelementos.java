package com.eddy.main;

import java.util.Scanner;

public class Invertirelementos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[6];

        System.out.println("Ingresa 6 números enteros:");

        // 1. Leer y guardar los números en el arreglo
        for (int i = 0; i < 6; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        // 2. Mostrar el arreglo original
        System.out.print("\nArreglo original: ");
        for (int i = 0; i < 6; i++) {
            System.out.print(numeros[i] + " ");
        }

        // 3. Invertir el arreglo
        // Intercambiamos el primero con el último, el segundo con el penúltimo, etc.
        for (int i = 0; i < 6 / 2; i++) {
            int temp = numeros[i];
            numeros[i] = numeros[6 - 1 - i];
            numeros[6 - 1 - i] = temp;
        }

        // 4. Mostrar el arreglo invertido
        System.out.print("\nArreglo invertido: ");
        for (int i = 0; i < 6; i++) {
            System.out.print(numeros[i] + " ");
        }

        sc.close();
    }
}

