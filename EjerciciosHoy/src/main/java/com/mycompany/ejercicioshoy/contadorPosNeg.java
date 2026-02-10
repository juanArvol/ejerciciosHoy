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
public class contadorPosNeg {
    Scanner sc = new Scanner(System.in);
    int numero;
    contadorPosNeg(){
        System.out.println("Ingrese un numero (0 para terminar):");
        numero = sc.nextInt();
        int contadorPos = 0;
        int contadorNeg = 0;
        
        while(numero != 0){
            numero = sc.nextInt();
            if(numero > 0){
                contadorPos++;
            } else{
                contadorNeg++;
            }
        }
        System.out.println("Cantidad de numeros positivos: " + contadorPos);
        System.out.println("Cantidad de numeros negativos: " + contadorNeg);
    }
}
