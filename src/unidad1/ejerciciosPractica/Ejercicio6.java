package unidad1.ejerciciosPractica;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio6 {
    final static Scanner sc = new Scanner(System.in);

    static void main() {
        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite", "Arroz", "Harina"};
        int[] cantidades = {0, 2, 3, 4, 6, 8};
        String nombreProducto;
        int nuevaCantidad;

        System.out.print("Modificación de Stock...\n\tIngrese el nombre de un producto: ");
        nombreProducto = sc.nextLine().trim();
        int pos = buscarProducto(produtos, nombreProducto);

        if (pos == -1) {
            System.out.println("Producto no encontrado.\nFinalizando el programa...");
        } else {
            do {
                System.out.println("Ingrese una cantidad\n\t(entre 0 y 100)");
                nuevaCantidad = sc.nextInt();
                sc.nextLine();
            } while (nuevaCantidad > 100 || nuevaCantidad < 0);
            cantidades[pos] = nuevaCantidad;
            System.out.println("Cantidad modificada...");
        }

        System.out.println(Arrays.toString(cantidades));
    }

    private static int buscarProducto(String[] produtos, String nombreProducto) {
        int i = 0;
        while (i < produtos.length && !produtos[i].equalsIgnoreCase(nombreProducto)) {
            i++;
        }
        if (i < produtos.length) return i;
        return -1;
    }
}
