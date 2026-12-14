package com.eddy.main;

import java.util.Scanner;

public class sumadeelmentos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[5];
        int suma = 0;

        System.out.println("Ingresa 5 números enteros:");

        // 1. Leer y guardar los números en el arreglo
        for (int i = 0; i < 5; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        // 2. Recorrer el arreglo y sumar
        for (int i = 0; i < 5; i++) {
            suma = suma + numeros[i];
        }

        // 3. Mostrar el resultado
        System.out.println("\nLa suma total de los elementos es: " + suma);

        sc.close();
    }
}
