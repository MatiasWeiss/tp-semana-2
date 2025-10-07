/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package validación.de.nota.entre.pkg0.y.pkg10;

import java.util.Scanner;

public class Ejercicio7_ValidacionNota {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int nota;
            do {
                System.out.print("Ingrese una nota (0-10): ");
                while (!sc.hasNextInt()) {
                    System.out.print("Entrada inválida. Ingrese una nota entre 0 y 10: ");
                    sc.next();
                }
                nota = sc.nextInt();
                if (nota < 0 || nota > 10) {
                    System.out.println("Error: Nota inválida. Ingrese una nota entre 0 y 10.");
                }
            } while (nota < 0 || nota > 10);
            
            System.out.println("Nota guardada correctamente: " + nota);
        }
    }
}
