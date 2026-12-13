package unidad1.ejerciciosPractica;

import java.util.Arrays;

public class Ejercicio8 {

    static void main(String[] args) {

        String listaClientes = "juan garcía, 1234, juan@gmail.com;" +
                "María pérez Ruperta, 5678, maria@gmail.com;" + "PedrO rubiales RosAles, 6812, pedro@gmail.com";
        String[] lineas = listaClientes.split(";");
        String[][] datos = new String[lineas.length][3];
        String[][] tablaClientes = new String[lineas.length][3];

        System.out.println("\nAnalizando lista de clientes...\n\nLista de clientes creada: ");
        llenarArrayDatos(datos, lineas);
        convertirCamelCase(datos);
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

    private static void convertirCamelCase(String[][] datos) {
        String[] nombre;
        String nombreFormateado = "";
        for (int i = 0; i < datos.length; i++) {
            nombre = datos[i][0].split("\\s+");
            for (int j = 0; j < nombre.length; j++) {
                nombreFormateado = nombreFormateado.concat(nombre[j].substring(0, 1).toUpperCase())
                        .concat(nombre[j].substring(1).toLowerCase()) + " ";
            }
            datos[i][0] = nombreFormateado;
            nombreFormateado = "";
        }
    }

//    private static void convertirMayusculas(String[][] datos) {
//        for (int i = 0; i < datos.length; i++){
//            datos[i][0] = datos[i][0].toUpperCase();
//        }
//    }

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
