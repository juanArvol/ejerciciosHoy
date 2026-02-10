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
public class descuentoCompra {
    Scanner sc = new Scanner(System.in);
    int cantidadProductos;
    double totalCompra;
    descuentoCompra(){
        System.out.println("Ingrese la cantidad de productos");
        cantidadProductos = sc.nextInt();
        
        for(int i=1; i<=cantidadProductos; i++){
            System.out.println("ingrese el precio del producto "+ i);
            double precioProducto = sc.nextDouble();
            totalCompra += precioProducto;
            
            if(totalCompra>100){
                double descuento = totalCompra * 0.10;
                double totalConDescuento = totalCompra - descuento;
                System.out.println("El total de la compra es: " + totalCompra);
                System.out.println("El descuento aplicado es: " + descuento);
                System.out.println("El total con descuento es: " + totalConDescuento);
            }else{
                System.out.println("El total de la compra es: " + totalCompra);
            }
        }
    }
}
