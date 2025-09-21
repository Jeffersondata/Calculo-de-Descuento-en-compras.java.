/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculodescuento;

/**
 *
 * @author HP
 */
public class CalculoDescuento {

    public static double calcularDescuento(double montoTotal, double porcentajeDescuento) {
        double descuento = montoTotal * (porcentajeDescuento / 100);
        return descuento;
    }
    public static double calcularDescuento(double montoTotal){
        double descuento = montoTotal * 0.10;
        return descuento;
    }
    public static void main(String[] args){
        double monto1 = 150.30;
         double monto2 = 380.23;
         double descuento1 = calcularDescuento(monto1);
         double total1 = monto1-descuento1;
        
         double descuento2 = calcularDescuento(monto2, 15);
         double total2 = monto2-descuento2;
        
        
        System.out.println("Compra1:");
        System.out.println("Monto total: $" + monto1);
        System.out.println("Descuento aplicativo: $" + descuento1);
        System.out.println("Monto final a pagar: $" + total1);
        
        System.out.println("\nCompra2:");
        System.out.println("Monto total: $" + monto2);
        System.out.println("Descuento aplicativo: $" + descuento2);
        System.out.println("Monto final a pagar: $" + total2);
    }
}
