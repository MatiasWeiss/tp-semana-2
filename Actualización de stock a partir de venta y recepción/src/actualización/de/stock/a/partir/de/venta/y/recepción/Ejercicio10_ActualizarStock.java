/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actualización.de.stock.a.partir.de.venta.y.recepción;

import java.util.Scanner;

public class Ejercicio10_ActualizarStock {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Ingrese el stock actual del producto: ");
            int stock = leerEntero(sc);
            System.out.print("Ingrese la cantidad vendida: ");
            int vendida = leerEntero(sc);
            System.out.print("Ingrese la cantidad recibida: ");
            int recibida = leerEntero(sc);
            
            int nuevoStock = actualizarStock(stock, vendida, recibida);
            System.out.println("El nuevo stock del producto es: " + nuevoStock);
        }
    }

    public static int actualizarStock(int stockActual, int cantidadVendida, int cantidadRecibida) {
        return stockActual - cantidadVendida + cantidadRecibida;
    }

    private static int leerEntero(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Entrada invalida. Ingrese un entero: ");
            sc.next();
        }
        return sc.nextInt();
    }
}
