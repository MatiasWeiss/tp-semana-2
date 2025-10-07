/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package contador.de.positivos.negativos.y.ceros;

import java.util.Scanner;

public class Ejercicio6_ContadorSignos {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int positivos = 0, negativos = 0, ceros = 0;
            for (int i = 1; i <= 10; i++) {
                System.out.print("Ingrese el numero " + i + ": ");
                while (!sc.hasNextInt()) {
                    System.out.print("Entrada invalida. Ingrese un entero: ");
                    sc.next();
                }
                int n = sc.nextInt();
                if (n > 0) positivos++;
                else if (n < 0) negativos++;
                else ceros++;
            }   System.out.println("Positivos: " + positivos);
            System.out.println("Negativos: " + negativos);
            System.out.println("Ceros: " + ceros);
        }
    }
}
