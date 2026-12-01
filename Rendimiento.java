/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.rendimiento;

/**
 *
 * @author Jose Miguel Zambrano Aguirre
 */
import java.util.Scanner;

public class Rendimiento {

 public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double nota;

        System.out.print("Ingrese una calificacion entre 0 y 10: ");
        nota = sc.nextDouble();

        if (nota < 0 || nota > 10) {
            System.out.println("Calificacion invalida");
        } else if (nota >= 9) {
            System.out.println("Excelente");
        } else if (nota >= 8) {
            System.out.println("Muy Bueno");
        } else if (nota >= 7) {
            System.out.println("Bueno");
        } else if (nota >= 5) {
            System.out.println("Regular");
        } else {
            System.out.println("Deficiente");
        }

        sc.close();
    }
}