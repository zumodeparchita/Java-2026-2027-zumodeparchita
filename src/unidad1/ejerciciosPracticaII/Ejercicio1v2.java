package unidad1.ejerciciosPracticaII;

import java.util.Scanner;

public class Ejercicio1v2 {
    final static Scanner sc = new Scanner(System.in);
    final static int ERROR_LONGITUD = 0, ERROR_ESPACIOS = 1, ERROR_MINUSCULAS = 2, ERROR_MAYUSCULAS = 3, ERROR_NUMEROS = 4, CONTRASENA_VALIDADA = 5, LONGITUD_MAXIMA = 8;
    final static String[] MENSAJES_ERROR = {"La contraseña debe contener al menos 8 caracteres...", "La contraseña no debe contener espacios...",
            "La contraseña debe contener al menos una minúscula...", "La contraseña debe contener al menos una mayúscula...",
            "La contraseña debe contener al menos un número...", "Contraseña validada..."};
    final static boolean[] errores = {false, false, true, true, true, false};

    static void main() {
        String nombreCompleto, nombreFormateado, contrasena, identificador;
        System.out.print("\nIngrese su nombre completo: ");
        nombreCompleto = sc.nextLine();
        nombreFormateado = formatearNombre(nombreCompleto);

        do {
            System.out.print("Ingrese su contraseña: ");
            contrasena = sc.nextLine();
            validarContrasena(contrasena);
            if (errores[ERROR_LONGITUD]
                    || errores[ERROR_ESPACIOS]
                    || errores[ERROR_NUMEROS]
                    || errores[ERROR_MAYUSCULAS]
                    || errores[ERROR_MINUSCULAS]) {

                System.out.println("Contraseña inválida: ");
            }
            for (int i = 0; i < errores.length; i++) {
                if (errores[i]) {
                    System.out.println("- " + MENSAJES_ERROR[i] + "\n");
                }
            }
        } while (!errores[CONTRASENA_VALIDADA]);

        identificador = generarIdentificador(nombreFormateado);

        System.out.println("Nombre completo: " + nombreFormateado);
        System.out.println("Identificador generado: " + identificador);

    }

    private static String formatearNombre(String nombreCompleto) {
        String nombreFormateado = "";
        String[] nombreSeparado = nombreCompleto.split("\\s");

        for (String s : nombreSeparado) {
            nombreFormateado = nombreFormateado.concat(s.substring(0, 1).toUpperCase())
                    .concat(s.substring(1).toLowerCase()
                            .concat(" "));
        }

        return nombreFormateado.trim();
    }

    private static void validarContrasena(String contrasena) {
        char letra;
        errores[0] = false;
        errores[1] = false;
        errores[2] = true;
        errores[3] = true;
        errores[4] = true;
        errores[5] = false;

        if (contrasena.length() < LONGITUD_MAXIMA) {
            errores[ERROR_LONGITUD] = true;
        }
        if (contrasena.contains(" ")) {
            errores[ERROR_ESPACIOS] = true;
        }
        int i = 0;

        do {
            letra = contrasena.charAt(i);
            if (Character.isDigit(letra) && errores[ERROR_NUMEROS]) {
                errores[ERROR_NUMEROS] = false;
            }
            if (Character.isUpperCase(letra) && errores[ERROR_MAYUSCULAS]) {
                errores[ERROR_MAYUSCULAS] = false;
            }
            if (Character.isLowerCase(letra) && errores[ERROR_MINUSCULAS]) {
                errores[ERROR_MINUSCULAS] = false;
            }
            i++;
        } while (i < contrasena.length() && (errores[ERROR_NUMEROS] || errores[ERROR_MAYUSCULAS] || errores[ERROR_MINUSCULAS]));

        if (!errores[ERROR_LONGITUD]
                && !errores[ERROR_ESPACIOS]
                && !errores[ERROR_NUMEROS]
                && !errores[ERROR_MAYUSCULAS]
                && !errores[ERROR_MINUSCULAS]) {
            errores[CONTRASENA_VALIDADA] = true;
        }
    }

    private static String generarIdentificador(String nombreFormateado) {
        String letras = "";
        String identificador;
        String[] partesNombre = nombreFormateado.split("\\s+");

        letras = letras.concat(partesNombre[0].substring(0, 1).toLowerCase()).concat(partesNombre[1].toLowerCase());
        letras = letras
                .replace("á", "a")
                .replace("é", "e")
                .replace("í", "i")
                .replace("ó", "o")
                .replace("ú", "u");
        identificador = letras + letras.length();

        return identificador;
    }
}
