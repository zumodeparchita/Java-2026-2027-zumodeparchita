package unidad1.ejerciciosPractica;

import java.util.Arrays;
import java.util.Random;

public class Ejercicio9 {
    static Random random = new Random();

    static void main() {
        int valor = 5;
        int numCerosRetornado;
        int numCerosContadosMain = 0;
        int[] numeros = new int[20];

        System.out.println("Array Creado: " + Arrays.toString(numeros));
        numCerosRetornado = rellenarArrayNumeros(numeros, valor);
        System.out.println("Array Rellenado" + Arrays.toString(numeros));

        for (int numero : numeros) {
            if (numero == 0) {
                numCerosContadosMain++;
            }
        }

        System.out.println("Numero de ceros contados en main: " + numCerosContadosMain);
        System.out.println("Numero de ceros retornado por metodo: " + numCerosRetornado);
    }

    private static int rellenarArrayNumeros(int[] numeros, int valor) {
        int maxLimite = valor + 1;
        int numCeros = 0;
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(0, maxLimite);
            if (numeros[i] == 0) {
                numCeros++;
            }
        }

        return numCeros;
    }
}
