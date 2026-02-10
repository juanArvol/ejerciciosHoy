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
public class tablaMultiplicar {
    Scanner sc = new Scanner(System.in);
    public tablaMultiplicar(){
        System.out.println("Ingrese el numero para mostrar su tabla de multiplicar:");
        int numero = sc.nextInt();
        System.out.println("Tabla de multiplicar del numero " + numero);
        for(int i=1; i<=10; i++){
            System.out.println(numero + " x " + i + " = " + (numero*i));
        }
    }
}