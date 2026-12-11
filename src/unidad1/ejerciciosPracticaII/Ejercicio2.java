package unidad1.ejerciciosPracticaII;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio2 {
    final static Random random = new Random();
    final static Scanner sc = new Scanner(System.in);
    //"ORDENADOR", "PROGRAMACION", "ALGORITMO", "VARIABLE",
    final static String[] DICCIONARIO = {"BUCLE"};
    final static int NUM_MAX_INTENTOS = 6;

    static void main() {
        String palabraSecreta = DICCIONARIO[random.nextInt(0, 1)];
        char[] intento = new char[palabraSecreta.length()];
        char letra;
        String letraIntentada;
        int vidasRestantes = NUM_MAX_INTENTOS;

        System.out.println("Comienza el juego del ahorcado!\n");
        rellenarIntento(intento);

        do {
            mostrarTablero(intento, vidasRestantes);

            do {
                System.out.print("Introduce una letra: ");
                letraIntentada = sc.nextLine().toUpperCase();
            } while ((letraIntentada.length() > 1) || !Character.isAlphabetic(letraIntentada.charAt(0)));
            letra = letraIntentada.charAt(0);

            vidasRestantes = comprobarIntento(intento, vidasRestantes, palabraSecreta, letraIntentada, letra);

        } while (vidasRestantes > 0 && !comprobarVictoria(intento, vidasRestantes, palabraSecreta));

        if (comprobarVictoria(intento, vidasRestantes, palabraSecreta)) {
            System.out.println("Felicidades!!! Has ganado!!!");
            mostrarTablero(intento, vidasRestantes);
        } else {
            System.out.println("Que pena... Has perdido...");
            mostrarTablero(intento, vidasRestantes);
            System.out.println("La palabra era: " + palabraSecreta);
        }
    }

    private static void rellenarIntento(char[] intento) {
        for (int i = 0; i < intento.length; i++) {
            intento[i] = '_';
        }
    }

    private static void mostrarTablero(char[] intento, int vidasRestantes) {
        System.out.print("Palabra: ");
        for (char c : intento) {
            System.out.print(c + " ");
        }
        System.out.println();
        System.out.println("Vidas restantes: " + vidasRestantes + "\n");
    }

    private static int comprobarIntento(char[] intento, int vidasRestantes, String palabraSecreta, String letraIntentada, char letra) {

        if (palabraSecreta.contains(letraIntentada)) {
            System.out.println("La letra " + letra + " aparece en la palabra.\n");
            for (int i = 0; i < intento.length; i++) {
                if (palabraSecreta.charAt(i) == letra) {
                    intento[i] = letra;
                }
            }
        } else {
            System.out.println("La letra " + letra + " no aparece en la palabra...\n");
            vidasRestantes--;
        }
        return vidasRestantes;
    }

    private static boolean comprobarVictoria(char[] intento, int vidasRestantes, String palabraSecreta) {
        int contSecreta = palabraSecreta.length(), contIntento = intento.length;
        for (int i = 0; i < intento.length; i++) {
            if (intento[i] == palabraSecreta.charAt(i)) {
                contIntento--;
            }
            contSecreta--;
        }
        return contSecreta == contIntento;
    }
}

