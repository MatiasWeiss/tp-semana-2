/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package impresión.recursiva.de.arrays.antes.y.después.de.modificar.un.elemento;

public class Ejercicio13_RecursivoPrecios {
    public static void main(String[] args) {
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};

        System.out.println("Precios originales:");
        imprimirRecursivo(precios, 0);

        // Modificar el tercer producto (índice 2) a 129.99
        precios[2] = 129.99;

        System.out.println("\nPrecios modificados:");
        imprimirRecursivo(precios, 0);
    }

    public static void imprimirRecursivo(double[] arr, int idx) {
        if (idx >= arr.length) return;
        System.out.println("Precio: $" + arr[idx]);
        imprimirRecursivo(arr, idx + 1);
    }
}
