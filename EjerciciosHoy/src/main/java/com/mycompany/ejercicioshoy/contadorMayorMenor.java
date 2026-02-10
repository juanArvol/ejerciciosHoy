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
public class contadorMayorMenor {
    Scanner sc = new Scanner(System.in);
    double numero;
    double intentoMayor=0;
    double intentoMenor;
    double mayor=0;
    double menor=0;
    contadorMayorMenor(){
        System.out.println("Bienvenido al comparador de numeros, porfavor ingrese un numero que no sea menor que 0");
        numero = sc.nextDouble();
        while(numero >=0){
            if(numero >= intentoMayor){
                intentoMayor=numero;
                mayor=numero;    
            }
            if(numero <= intentoMayor){
                intentoMenor=numero;
                menor=numero;    
            }
            numero = sc.nextInt();
        }
        System.out.println("El mayor es: "+mayor);
        System.out.println("El menor es: "+menor);
    }
}
 