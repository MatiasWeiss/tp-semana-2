/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package verificación.de.año.bisiesto;

import java.util.Scanner;

public class Ejercicio1_Bisiesto {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Ingrese un anio: ");
            while (!sc.hasNextInt()) {
                System.out.print("Entrada inválida. Ingrese un año (entero): ");
                sc.next();
            }
            int año = sc.nextInt();
            if (esBisiesto(año)) {
                System.out.println("El anio " + año + " es bisiesto.");
            } else {
                System.out.println("El anio " + año + " no es bisiesto.");
            }
        }
    }

    public static boolean esBisiesto(int año) {
        return (año % 4 == 0 && año % 100 != 0) || (año % 400 == 0);
    }
}
