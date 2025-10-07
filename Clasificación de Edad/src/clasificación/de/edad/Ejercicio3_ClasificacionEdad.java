/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clasificación.de.edad;

import java.util.Scanner;

public class Ejercicio3_ClasificacionEdad {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Ingrese su edad: ");
            int edad = leerEdad(sc);
            
            if (edad < 12) {
                System.out.println("Eres un Ninio.");
            } else if (edad <= 17) {
                System.out.println("Eres un Adolescente.");
            } else if (edad <= 59) {
                System.out.println("Eres un Adulto.");
            } else {
                System.out.println("Eres un Adulto mayor.");
            }
        }
    }

    private static int leerEdad(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Entrada inválida. Ingrese una edad (entero): ");
            sc.next();
        }
        int edad = sc.nextInt();
        if (edad < 0) {
            System.out.println("Edad inválida. Se asumirá 0.");
            edad = 0;
        }
        return edad;
    }
}
