/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.contasenacorrecta;

/**
 * @author Jose Miguel Zambrano Aguirre
 */

import java.util.Scanner;

public class ContasenaCorrecta {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String contrasena;

        do {
            System.out.print("Ingrese la contrasena: ");
            contrasena = sc.nextLine();

        } while (!contrasena.equals("java2026"));

        System.out.println("Acceso concedido");

        sc.close();
    }
}