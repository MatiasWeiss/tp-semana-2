/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculopreciofinalimpuestodescuento;

import java.util.Scanner;

public class Ejercicio8_PrecioFinal {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Ingrese el precio base del producto: ");
            double precioBase = leerDouble(sc);
            System.out.print("Ingrese el impuesto en porcentaje (Ejemplo: 10 para 10%): ");
            double impuesto = leerDouble(sc);
            System.out.print("Ingrese el descuento en porcentaje (Ejemplo: 5 para 5%): ");
            double descuento = leerDouble(sc);
            
            double precioFinal = calcularPrecioFinal(precioBase, impuesto, descuento);
            System.out.println("El precio final del producto es: " + precioFinal);
        }
    }

    public static double calcularPrecioFinal(double precioBase, double impuestoPct, double descuentoPct) {
        double impuesto = precioBase * (impuestoPct / 100.0);
        double descuento = precioBase * (descuentoPct / 100.0);
        return precioBase + impuesto - descuento;
    }

    private static double leerDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.print("Entrada inválida. Ingrese un número: ");
            sc.next();
        }
        return sc.nextDouble();
    }
}
