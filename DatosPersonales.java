/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.datospersonales;

/**
 * @author Jose Miguel Zambrano Aguirre
 */

import java.util.Scanner;

public class DatosPersonales {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String nombre, carrera;
        int edad;
        double estatura;

        System.out.print("Ingrese su nombre: ");
        nombre = sc.nextLine();

        System.out.print("Ingrese su edad: ");
        edad = sc.nextInt();
        sc.nextLine();

        System.out.print("Ingrese su carrera: ");
        carrera = sc.nextLine();

        System.out.print("Ingrese su estatura: ");
        estatura = sc.nextDouble();

        System.out.println("\n--- Datos Personales ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Carrera: " + carrera);
        System.out.println("Estatura: " + estatura);

        sc.close();
    }
}