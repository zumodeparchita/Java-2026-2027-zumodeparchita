package unidad1.ejerciciosPractica;

import java.util.Scanner;

public class Ejercicio4 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int num;
        do {
            System.out.print("Introduce un número (0 para rematar): ");
            num = sc.nextInt();
            sc.nextLine();

            if (num > 0) {
                for (int i = num; i >= 0; i--) {
                    System.out.print(i + " ");
                }
            }
            if (num < 0) {
                for (int i = num; i <= 0; i++) {
                    System.out.print(i + " ");
                }
            }

            System.out.println("\n");
        } while (num != 0);
        System.out.println("Fin do programa.");

    }
}
