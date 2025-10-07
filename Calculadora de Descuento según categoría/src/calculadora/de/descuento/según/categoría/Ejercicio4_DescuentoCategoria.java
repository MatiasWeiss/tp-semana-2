/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadora.de.descuento.según.categoría;

import java.util.Scanner;

public class Ejercicio4_DescuentoCategoria {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Ingrese el precio del producto: ");
            double precio = leerDouble(sc);
            System.out.print("Ingrese la categoria del producto (A, B o C): ");
            String cat = sc.next().trim().toUpperCase();
            
            double descuentoPct;
            switch (cat) {
                case "A" -> descuentoPct = 10.0;
                case "B" -> descuentoPct = 15.0;
                case "C" -> descuentoPct = 20.0;
                default -> {
                    System.out.println("Categoría inválida. Se aplicará 0% de descuento.");
                    descuentoPct = 0.0;
                }
            }
            
            double descuento = precio * (descuentoPct / 100.0);
            double precioFinal = precio - descuento;
            
            System.out.println("Precio original: " + precio);
            System.out.println("Descuento aplicado: " + descuentoPct + "%");
            System.out.println("Precio final: " + precioFinal);
        }
    }

    private static double leerDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.print("Entrada inválida. Ingrese un número: ");
            sc.next();
        }
        return sc.nextDouble();
    }
}
