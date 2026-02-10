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
public class areaRectangulo {
    Scanner sc = new Scanner(System.in);
    int base;
    int altura;
    
    areaRectangulo(){
        System.out.println("Ingrese la base del rectangulo");
        base= sc.nextInt();
        System.out.println("Ingrese la altura del rectangulo");
        altura = sc.nextInt();
    
        int area = base * altura;
        int perimetro = 2 * (base + altura);
        System.out.println("El area del rectangulo es: " + area);
        System.out.println("El perimetro del rectangulo es: " + perimetro);
    }
}
