/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package composición.de.funciones.para.costo.de.envío.y.total.de.compra;

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio9_EnvioTotal {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in).useLocale(Locale.US)) {
            System.out.print("Ingrese el precio del producto: ");
            double precio = leerDouble(sc);
            System.out.print("Ingrese el peso del paquete en kg: ");
            double peso = leerDouble(sc);
            System.out.print("Ingrese la zona de envio (Nacional/Internacional): ");
            String zona = sc.next().trim();
            
            double costoEnvio = calcularCostoEnvio(peso, zona);
            double total = calcularTotalCompra(precio, costoEnvio);
            
            System.out.println("El costo de envio es: " + costoEnvio);
            System.out.println("El total a pagar es: " + total);
        }
    }

    public static double calcularCostoEnvio(double peso, String zona) {
        String z = zona.trim().toLowerCase();
        if (z.startsWith("n")) { // Nacional
            return 5.0 * peso;
        } else { // Internacional u otra
            return 10.0 * peso;
        }
    }

    public static double calcularTotalCompra(double precioProducto, double costoEnvio) {
        return precioProducto + costoEnvio;
    }

    private static double leerDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.print("Entrada invalida. Ingrese un numero: ");
            sc.next();
        }
        return sc.nextDouble();
    }
}
