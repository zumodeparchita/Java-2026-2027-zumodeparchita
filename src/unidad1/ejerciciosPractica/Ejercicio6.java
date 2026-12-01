package unidad1.ejerciciosPractica;

import java.util.Scanner;

public class Ejercicio6 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite"};
        int[] cantidades = {0, 2, 3, 4};
        String nombreProducto;
        int nuevaCantidad;
        int i = 0;
        boolean cantidadModificada = false;

        System.out.print("Modificación de Stock...\n\tIngrese el nombre de un producto: ");
        nombreProducto = sc.nextLine().trim();
        do {
            if (!produtos[i].equalsIgnoreCase(nombreProducto)) {
            } else {
                do {
                    System.out.println("Ingrese una cantidad\n\t(entre 0 y 100)");
                    nuevaCantidad = sc.nextInt();
                    sc.nextLine();
                } while (nuevaCantidad > 100 || nuevaCantidad < 0);
                cantidades[i] = nuevaCantidad;
                System.out.println("Cantidad modificada...");
                cantidadModificada = true;
            }
            i++;
        } while (i < produtos.length && !produtos[i - 1].equalsIgnoreCase(nombreProducto));

        if (!cantidadModificada) {
            System.out.println("Producto no encontrado.\nFinalizando el programa...");
        }

    }
}
