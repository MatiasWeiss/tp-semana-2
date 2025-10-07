/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package determinar.el.mayor.de.tres.números;

import java.util.Scanner;

public class Ejercicio2_MayorTres {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Ingrese el primer numero: ");
            int a = leerEntero(sc);
            System.out.print("Ingrese el segundo numero: ");
            int b = leerEntero(sc);
            System.out.print("Ingrese el tercer numero: ");
            int c = leerEntero(sc);
            
            int mayor = Math.max(a, Math.max(b, c));
            System.out.println("El mayor es: " + mayor);
        }
    }

    private static int leerEntero(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Entrada inválida. Ingrese un numero entero: ");
            sc.next();
        }
        return sc.nextInt();
    }
}
