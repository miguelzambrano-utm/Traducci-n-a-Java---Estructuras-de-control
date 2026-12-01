/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.edadmayormenor;

/**
 *
 * @author Jose Miguel Zambrano Aguirre
 */
import java.util.Scanner;

public class EdadMayorMenor {

 public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int edad;

        System.out.print("Ingrese su edad: ");
        edad = sc.nextInt();

        if (edad >= 18) {
            System.out.println("Es mayor de edad");
        }

        sc.close();
    }
}