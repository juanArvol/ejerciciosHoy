/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicioshoy;
/**
 *
 * @author Arvol
 */

import java.util.Scanner;

public class calculoSalario{
    Scanner sc = new Scanner(System.in);
    String explotado;
    byte horasExplotado;
    short pagoHora;
    
    calculoSalario(){
        System.out.println("Ingrese el nombre del empleado");
        explotado = sc.nextLine();
        System.out.println("Ingrese las horas trabajadas");
        horasExplotado = sc.nextByte();
        System.out.println("Ingrese el pago por hora");
        pagoHora = sc.nextShort();
        
        int salario = horasExplotado * pagoHora;
    
        System.out.println("El salario de " + explotado + " es de: " + salario);
    }
}
