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
public class comparador {
    Scanner sc = new Scanner(System.in);
    int n1;
    int n2;
    
    comparador(){
        System.out.println("ingrese el primer numero");
        n1 = sc.nextInt();
        System.out.println("ingrese el segundo numero");
        n2 = sc.nextInt();
        
        if(n1!=n2){
            if(n1>=n2){
                System.out.println("el primer numero es mayor");
            }else{
                System.out.println("el segundo numero es mayor");
            }
        }else{
            System.out.println("ambos numeros son iguales");
        }
    }
}

