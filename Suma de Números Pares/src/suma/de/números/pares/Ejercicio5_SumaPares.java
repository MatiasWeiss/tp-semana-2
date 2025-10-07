/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package suma.de.números.pares;

import java.util.Scanner;

public class Ejercicio5_SumaPares {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int sumaPares = 0;
            while (true) {
                System.out.print("Ingrese un numero (0 para terminar): ");
                while (!sc.hasNextInt()) {
                    System.out.print("Entrada invalida. Ingrese un numero entero: ");
                    sc.next();
                }
                int n = sc.nextInt();
                if (n == 0) break;
                if (n % 2 == 0) sumaPares += n;
            }
            System.out.println("La suma de los numeros pares es: " + sumaPares);
        }
    }
}
