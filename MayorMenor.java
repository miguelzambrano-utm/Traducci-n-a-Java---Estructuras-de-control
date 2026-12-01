/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mayormenor;

/**
 * @author Jose Miguel Zambrano Aguirre
 */

import java.util.Scanner;

public class MayorMenor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double numero, mayor, menor;
        int i;

        System.out.print("Ingrese el numero 1: ");
        numero = sc.nextDouble();

        mayor = numero;
        menor = numero;

        for (i = 2; i <= 10; i++) {

            System.out.print("Ingrese el numero " + i + ": ");
            numero = sc.nextDouble();

            if (numero > mayor) {
                mayor = numero;
            }

            if (numero < menor) {
                menor = numero;
            }
        }

        System.out.println("Numero mayor: " + mayor);
        System.out.println("Numero menor: " + menor);

        sc.close();
    }
}