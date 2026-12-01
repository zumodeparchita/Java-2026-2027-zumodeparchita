package unidad1.ejerciciosPractica;

import java.util.Scanner;

public class Ejercicio3 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int jugadores, partidos, goles = 0;
        System.out.print("Introduce el número de jugadores: ");
        jugadores = sc.nextInt();
        sc.nextLine();


        System.out.print("Introduce el número de partidos: ");
        partidos = sc.nextInt();
        sc.nextLine();

        System.out.println("\nIntroduce el número de goles de cada jugador...\n");

        for (int i = 1; i <= jugadores; i++) {
            for (int j = 1; j <= partidos; j++) {
                System.out.print("Jugador " + i + ", Partido " + j + ": ");
                goles = goles + sc.nextInt();
                sc.nextLine();
            }
        }
        System.out.println("\n\tTotal de goles: " + goles);

    }
}
