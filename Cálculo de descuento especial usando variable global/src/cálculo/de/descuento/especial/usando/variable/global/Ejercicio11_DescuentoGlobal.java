/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cálculo.de.descuento.especial.usando.variable.global;

import java.util.Scanner;

public class Ejercicio11_DescuentoGlobal {
    private static final double DESCUENTO_GLOBAL = 0.10; // 10%

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Ingrese el precio del producto: ");
            double precio = leerDouble(sc);
            
            double descuentoAplicado = calcularDescuentoEspecial(precio);
            double precioFinal = precio - descuentoAplicado;
            
            System.out.println("El descuento especial aplicado es: " + descuentoAplicado);
            System.out.println("El precio final con descuento es: " + precioFinal);
        }
    }

    public static double calcularDescuentoEspecial(double precio) {
        double descuentoAplicado = precio * DESCUENTO_GLOBAL;
        return descuentoAplicado;
    }

    private static double leerDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.print("Entrada invalida. Ingrese un numero: ");
            sc.next();
        }
        return sc.nextDouble();
    }
}
