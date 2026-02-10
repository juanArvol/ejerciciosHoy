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
public class conversionMoneda {
    Scanner sc = new Scanner(System.in);
    double dolares;
    double euros;
    double valorEuro = 0.92;
    
    public conversionMoneda(){
        System.out.println("Ingrese la cantidad en dolares a convertir a euros:");
        dolares = sc.nextDouble();
        euros = dolares * valorEuro;
        System.out.println(dolares + " dolares son " + euros + " euros.");
    }
}
