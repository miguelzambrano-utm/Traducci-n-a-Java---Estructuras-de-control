/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.dieznumeros;

/**
 * @author Jose Miguel Zambrano Aguirre
 */

import java.util.Scanner;

public class DiezNumeros {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero, i, suma = 0;
        double promedio;

        for (i = 1; i <= 10; i++) {

            System.out.print("Ingrese el numero " + i + ": ");
            numero = sc.nextInt();

            suma = suma + numero;
        }

        promedio = (double) suma / 10;

        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);

        sc.close();
    }
}