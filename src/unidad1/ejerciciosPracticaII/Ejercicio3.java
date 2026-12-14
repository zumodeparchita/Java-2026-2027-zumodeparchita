package unidad1.ejerciciosPracticaII;

import java.util.Scanner;

public class Ejercicio3 {
    final static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        char[][] butacas = new char[5][6];
        int opcion;
        rellenarButacasVacias(butacas);
        do {
            System.out.println("--- Reserva de entradas ---");
            System.out.println("1. Consultar la sala");
            System.out.println("2. Reservar una butaca");
            System.out.println("3. Reservar un grupo");
            System.out.println("4. Consultar estadísticas");
            System.out.println("5. Salir");
            System.out.println();
            System.out.print("Escoge una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();
            if (opcion > 5 || opcion < 1) {
                System.out.println("Ingrese un valor válido...\n");
            }
            switch (opcion) {
                case 1:
                    consultarSala(butacas);
                    break;
                case 2:
                    reservarButaca(butacas);
                    break;
                case 3:
                    reservarGrupo(butacas);
                    break;
                case 4:
                    break;

            }
        } while (opcion != 5);

        System.out.println("Finalizando programa...");
    }

    private static void rellenarButacasVacias(char[][] butacas) {
        for (int i = 0; i < butacas.length; i++) {
            for (int j = 0; j < butacas[0].length; j++) {
                butacas[i][j] = 'L';
            }
        }
    }

    private static void consultarSala(char[][] butacas) {
        System.out.println("        1 2 3 4 5 6");
        for (int i = 0; i < butacas.length; i++) {
            System.out.print("Fila " + (i + 1) + ": ");
            for (int j = 0; j < butacas[0].length; j++) {
                System.out.print(butacas[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    private static void reservarButaca(char[][] butacas) {
        int fila, columna;

        do {
            System.out.println("Reservar butaca...");
            System.out.println("\tIntroduce la fila: ");
            fila = (sc.nextInt() - 1);
            sc.nextLine();
            System.out.println("\tIntroduce la columna: ");
            columna = (sc.nextInt() - 1);
            sc.nextLine();
            if ((fila > 0 && fila <= 5 && columna > 0 && columna <= 6) && butacas[fila][columna] == 'X') {
                System.out.println("Lo siento... La butaca seleccionada ya está ocupada.\n");
            }
        } while ((fila < 0 || fila > 5 && columna < 0 || columna > 6) || butacas[fila][columna] != 'L');
        butacas[fila][columna] = 'X';
        System.out.println("Butaca reservada correctamente...\n");
    }

    private static void reservarGrupo(char[][] butacas) {
        int fila, nPersonas;
        System.out.println("\nReservar grupo...");
        do {
            System.out.println("\tIntroduce la fila: ");
            fila = sc.nextInt();
            sc.nextLine();
            System.out.println("\tIntroduce el número de personas: ");
            nPersonas = sc.nextInt();
            sc.nextLine();
        } while (fila < 0 || fila > 5 && nPersonas < 2 || nPersonas > 6);

        for (int i = 0; i < butacas.length; i++) {

        }
    }
}

}
