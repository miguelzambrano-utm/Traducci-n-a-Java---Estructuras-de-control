/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sumapositivos;

/**
 * @author Jose Miguel Zambrano Aguirre
 */

import java.util.Scanner;

public class SumaPositivos {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double numero, suma = 0;
        int cantidad = 0;

        System.out.print("Ingrese un numero: ");
        numero = sc.nextDouble();

        while (numero >= 0) {

            if (numero > 0) {
                cantidad++;
                suma = suma + numero;
            }

            System.out.print("Ingrese otro numero: ");
            numero = sc.nextDouble();
        }

        System.out.println("Cantidad de numeros: " + cantidad);
        System.out.println("Suma total: " + suma);

        sc.close();
    }
}