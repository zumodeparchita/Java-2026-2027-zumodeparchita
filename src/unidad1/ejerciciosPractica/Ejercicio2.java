package unidad1.ejerciciosPractica;

public class Ejercicio2 {
    static void main() {
        final int MONTO_OBJETIVO = 45;
        int ahorroSemanal = 3;
        int totalAhorrado = 0, i = 0, semana = 0;
        while (totalAhorrado < MONTO_OBJETIVO) {
            i = i + ahorroSemanal;
            semana++;
            System.out.println("Semana " + semana + ": " + i + " €");
            totalAhorrado += i;
        }
        System.out.println("Total ahorrado: " + totalAhorrado + " €");
        System.out.println();
        System.out.println("El niño puede comprar el juguete después de " + semana + " semanas.");
    }
}
