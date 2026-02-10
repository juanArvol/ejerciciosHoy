/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicioshoy;
import java.util.Scanner;
/**
 *
 * @author Aprendiz
 */
public class sumaNumeros {
    Scanner sc = new Scanner(System.in);
    int limite;

    sumaNumeros(){
        System.out.println("Ingrese el limite hasta donde desea sumar los numeros:");
        limite = sc.nextInt();
        int suma = 0;
        for(int i=1; i<=limite; i++){
            suma += i;
        }
        System.out.println("La suma de los numeros desde 1 hasta " + limite + " es: " + suma);
    }
}
