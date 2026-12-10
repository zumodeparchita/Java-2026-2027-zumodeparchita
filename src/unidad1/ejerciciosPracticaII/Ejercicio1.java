package unidad1.ejerciciosPracticaII;

import java.util.Scanner;

public class Ejercicio1 {
    final static Scanner sc = new Scanner(System.in);
    final static int ERROR_LONGITUD = 0, ERROR_ESPACIOS = 1, ERROR_MINUSCULAS = 2, ERROR_MAYUSCULAS = 3, ERROR_NUMEROS = 4, CONTRASENA_VALIDADA = 5;
    final static String[] MENSAJES_ERROR = {"La contraseña debe contener al menos 8 caracteres...", "La contraseña no debe contener espacios...",
            "La contraseña debe contener al menos una minúscula...", "La contraseña debe contener al menos una mayúscula...",
            "La contraseña debe contener al menos un número...", "Contraseña validada..."};

    static void main() {
        String nombreCompleto, nombreFormateado, contrasena;
        int resultadoValidacion;
        System.out.print("\nIngrese su nombre completo: ");
        nombreCompleto = sc.nextLine();
        nombreFormateado = formatearNombre(nombreCompleto);
        do {
            System.out.print("Ingrese su contraseña: ");
            contrasena = sc.nextLine();
            resultadoValidacion = validarContrasena(contrasena);
            System.out.println("\n" + MENSAJES_ERROR[resultadoValidacion] + "\n");
        } while (resultadoValidacion != 5);


    }

    private static String formatearNombre(String nombreCompleto) {
        String nombreFormateado = "";
        String[] nombreSeparado = nombreCompleto.split("\\s");

        for (String s : nombreSeparado) {
            nombreFormateado = nombreFormateado.concat(s.substring(0, 1).toUpperCase())
                    .concat(s.substring(1).toLowerCase()
                            .concat(" "));
        }

        return nombreFormateado;
    }

    private static int validarContrasena(String contrasena) {
        char letra;
        if (contrasena.length() < 8) {
            return ERROR_LONGITUD;
        }
        if (contrasena.contains(" ")) {
            return ERROR_ESPACIOS;
        }

        int i = 0;

        boolean hayNumeros = false;
        boolean hayMinusculas = false;
        boolean hayMayusculas = false;

        do {
            letra = contrasena.charAt(i);
            if (Character.isDigit(letra) && !hayNumeros) {
                hayNumeros = true;
            }
            if (Character.isUpperCase(letra) && !hayMayusculas) {
                hayMayusculas = true;
            }
            if (Character.isLowerCase(letra) && !hayMinusculas) {
                hayMinusculas = true;
            }
            i++;
        } while (i < contrasena.length() && (!hayNumeros || !hayMayusculas || !hayMinusculas));

        if (!hayNumeros) return ERROR_NUMEROS;
        if (!hayMayusculas) return ERROR_MAYUSCULAS;
        if (!hayMinusculas) return ERROR_MINUSCULAS;

        return CONTRASENA_VALIDADA;
    }
}
