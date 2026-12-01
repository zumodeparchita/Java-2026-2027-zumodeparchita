package unidad1.ejerciciosPractica;

public class Ejercicio1 {
    static void main() {
        final int AHORRO_DIARIO = 1;
        final int TIEMPO_AHORRO = 30;
        int totalAhorrado = 0;

        for (int i = AHORRO_DIARIO; i <= TIEMPO_AHORRO; i++) {

            System.out.println("Dia " + i + ": " + i + " €");
            totalAhorrado += i;
        }
        System.out.println("Total ahorrado: " + totalAhorrado + " €");
    }
}
