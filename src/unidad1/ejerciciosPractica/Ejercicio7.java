package unidad1.ejerciciosPractica;

import java.util.Scanner;

public class Ejercicio7 {
    final static Scanner sc = new Scanner(System.in);

    static void main(String[] args) {
        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite"};
        int[] cantidades = {0, 2, 3, 4};
        double[] prezos = {1.05, 1.12, 0.35, 7.50};
        String nombre;
        int posProductoEncontrado;
        int cantidad;
        double totalPagar = 0;

        do {
            System.out.print("\nNombre del producto (FIN para rematar): ");
            nombre = sc.nextLine();
            if (!nombre.equalsIgnoreCase("FIN")) {
                posProductoEncontrado = buscarProducto(produtos, nombre);

                if (posProductoEncontrado == -1) {
                    System.out.println("Producto no encontrado...");
                } else {
                    do {
                        System.out.print("Cantidad: ");
                        cantidad = sc.nextInt();
                        sc.nextLine();
                        comprobarExistencia(cantidades, cantidad, posProductoEncontrado);
                    } while (cantidad < 0 || cantidad > cantidades[posProductoEncontrado]);

                    cantidades[posProductoEncontrado] = cantidades[posProductoEncontrado] - cantidad;
                    totalPagar += (prezos[posProductoEncontrado] * cantidad);
                }
            }

        } while (!nombre.equalsIgnoreCase("FIN"));
        System.out.println();
        System.out.println("Total a pagar: " + totalPagar);
    }

    private static int buscarProducto(String[] produtos, String nombreProducto) {
        int i = 0;
        while (i < produtos.length && !produtos[i].equalsIgnoreCase(nombreProducto)) {
            i++;
        }
        if (i < produtos.length) return i;
        return -1;
    }

    private static void comprobarExistencia(int[] cantidades, int cantidad, int posProductoEncontrado) {
        if (cantidad > cantidades[posProductoEncontrado]) {
            if (cantidades[posProductoEncontrado] == 0) {
                System.out.println("Lo siento, no tenemos existencia de ese producto. (ingrese 0 para salir de la selección de cantidad)");
            } else {
                System.out.println("Lo siento... Solo tenemos " + cantidades[posProductoEncontrado] + " de este producto.");
            }
        }
    }
}
