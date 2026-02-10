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
public class passOrNot {
    Scanner sc = new Scanner(System.in);
    String n;
    int cantidadNotas;
    double sumaNotas;
    double promedio;
    double limite = 60;
    boolean pass;
    public passOrNot(){
        System.out.println("Ingrese el nombre del estudiante:");
        n = sc.nextLine();
        System.out.println("Ingrese la cantidad de notas a promediar:");
        cantidadNotas = sc.nextInt();
        for(int i = 1; i <= cantidadNotas; i++){
            System.out.println("Ingrese la nota " + i + ":");
            double nota = sc.nextDouble();
            sumaNotas += nota;
        }
        promedio = sumaNotas / cantidadNotas;
        if(promedio>=limite){
            pass=true;
        }else{
            pass=false;
        }
        System.out.println("El promedio de " + n + " es: " + promedio+ " con el resultado de aprobado: "+pass);
    }
}
