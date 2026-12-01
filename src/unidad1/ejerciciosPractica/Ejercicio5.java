package unidad1.ejerciciosPractica;

public class Ejercicio5 {

    static void main() {

        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite", "Queso", "Arroz", "Perico", "Coca"};
        int[] cantidades = {0, 2, 2, 2, 2, 2, 2, 2};
        int max = 0;
        int pos;
        System.out.println("Productos de los que hay más unidades...\n");

        for (int cantidad : cantidades) {
            if (cantidad > max) {
                max = cantidad;
            }
        }
        for (int i = 0; i < cantidades.length; i++) {
            if (cantidades[i] == max) {
                pos = i;
                System.out.println("\t" + produtos[pos] + ": " + cantidades[pos] + " unidades");
            }
        }
    }
}
