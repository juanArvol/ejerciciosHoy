/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicioshoy;
import java.util.Scanner;
/**
 *
 * @author Arvol
 */
public class EjerciciosHoy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("seleccione el ejercicio a mostra (1-15)");
        byte ejercicio = sc.nextByte();
        
        switch(ejercicio){
            case 1:
                System.out.println("Ejercicio 1: Calculo de Salario");
                calculoSalario cs = new calculoSalario();
                break;
            case 2:
                System.out.println("Ejercicio 2: Area y Perimetro de un Rectangulo");
                areaRectangulo ar = new areaRectangulo();
                break;
            case 3: 
                System.out.println("Ejercicio 3: conversion dollar to euro");
                conversionMoneda cm = new conversionMoneda();
            
                break;
            case 4:
                System.out.println("Ejercicio 4: Calculo de notas");
                promedioNotas pn = new promedioNotas();
                break;
                
            case 5:
                System.out.println("Ejercicio 5: Comparador de numeros");
                comparador c = new comparador();
                break;
            case 6:
                System.out.println("Ejercicio 6: Aprobado o Reprobado");
                passOrNot pon = new passOrNot();
                break;
            case 7:
                System.out.println("Ejercicio 7: Mayor de tres numeros");
                comparador3 c3 = new comparador3();
                break;
            case 8:
                System.out.println("Ejercicio 8: Descuento por compra");
                descuentoCompra dc = new descuentoCompra();
                break;
            case 9:
                System.out.println("Ejercicio 9: Tablas de multiplicar");
                tablaMultiplicar tm = new tablaMultiplicar();
                break;
            case 10:
                System.out.println("Ejercicio 10: Suma de numeros");
                sumaNumeros sm = new sumaNumeros();
                break;
            case 11:
                System.out.println("Ejercicio 11: Contador positivos o negativos");
                contadorPosNeg cpn = new contadorPosNeg();
                break;
            case 12:
                System.out.println("Ejercicio 12: Numero mayor y menor");
                contadorMayorMenor cmm = new contadorMayorMenor();
                break;
        }
    }
}
