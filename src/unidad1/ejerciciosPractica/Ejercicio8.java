package unidad1.ejerciciosPractica;

import java.util.Arrays;

public class Ejercicio8 {

    static void main(String[] args) {

        String listaClientes = "juan garcía, 1234, juan@gmail.com;" +
                "María pérez, 5678, maria@gmail.com";
        String[] lineas = listaClientes.split(";");
        String[][] datos = new String[lineas.length][3];
        String[][] tablaClientes = new String[lineas.length][3];

        System.out.println("\nAnalizando lista de clientes...\n\nLista de clientes creada: ");
        llenarArrayDatos(datos, lineas);
        convertirCamelCase(datos, lineas);
        llenarArrayClientes(datos, tablaClientes);

        for (int i = 0; i < tablaClientes.length; i++) {
            for (int j = 0; j < tablaClientes[0].length; j++) {
                System.out.print(tablaClientes[i][j]);
            }
            System.out.println();
        }

    }

    private static void llenarArrayDatos(String[][] datos, String[] lineas) {
        for (int i = 0; i < datos.length; i++) {
            for (int j = 0; j < datos[0].length; j++) {
                datos[i] = lineas[i].split(",\\s+");
            }
        }
    }

    private static void convertirCamelCase(String[][] datos, String[] lineas) {
        String[] convertidoCamelCase = new String[lineas.length];
        for (int i = 0; i < datos.length; i++) {
            convertidoCamelCase = datos[i][0].split("\\s+");
            for (int j = 0; j < convertidoCamelCase.length; j++) {
                convertidoCamelCase[j] = convertidoCamelCase[j].toLowerCase().substring(0, 1).toUpperCase().concat(convertidoCamelCase[j].substring(1));

            datos[i][0] = datos[i][0].concat(convertidoCamelCase[i]).concat(convertidoCamelCase[j]);
            }
            System.out.println(Arrays.toString(convertidoCamelCase));
        }

    }

    private static void llenarArrayClientes(String[][] datos, String[][] tablaClientes) {

        for (int i = 0; i < datos.length; i++) {
            tablaClientes[i][0] = "Nombre: ";
            tablaClientes[i][1] = "Identificador: ";
            tablaClientes[i][2] = "Email: ";

        }
        for (int i = 0; i < datos.length; i++) {
            for (int j = 0; j < datos[0].length; j++) {
                tablaClientes[i][j] = tablaClientes[i][j].concat(datos[i][j] + "  ");
            }
        }
    }
}
