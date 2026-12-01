/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.multiplicarnumero;

/**
 * @author Jose Miguel Zambrano Aguirre
 */

import java.util.Scanner;

public class MultiplicarNumero {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero, i, resultado;

        System.out.print("Ingrese un numero entero: ");
        numero = sc.nextInt();

        for (i = 1; i <= 12; i++) {

            resultado = numero * i;

            System.out.println(numero + " x " + i + " = " + resultado);
        }

        sc.close();
    }
}