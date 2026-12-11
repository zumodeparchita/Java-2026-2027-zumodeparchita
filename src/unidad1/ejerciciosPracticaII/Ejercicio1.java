package unidad1.ejerciciosPracticaII;

import java.util.Scanner;

public class Ejercicio1 {
    final static Scanner sc = new Scanner(System.in);
    final static int ERROR_LONGITUD = 0, ERROR_ESPACIOS = 1, ERROR_MINUSCULAS = 2, ERROR_MAYUSCULAS = 3, ERROR_NUMEROS = 4, CONTRASENA_VALIDADA = 5, LONGITUD_MAXIMA = 8;
    final static String[] MENSAJES_ERROR = {"La contraseña debe contener al menos 8 caracteres...", "La contraseña no debe contener espacios...",
            "La contraseña debe contener al menos una minúscula...", "La contraseña debe contener al menos una mayúscula...",
            "La contraseña debe contener al menos un número...", "Contraseña validada..."};

    static void main() {
        String nombreCompleto, nombreFormateado, contrasena, identificador;
        System.out.print("\nIngrese su nombre completo: ");
        nombreCompleto = sc.nextLine();
        nombreFormateado = formatearNombre(nombreCompleto);

        boolean contrasenaValidada = false;
        do {
            System.out.print("Ingrese su contraseña: ");
            contrasena = sc.nextLine();
            String[] errores = validarContrasena(contrasena);
            if (!errores[0].equals("5")) {
                System.out.println("\nContraseña inválida: ");
            }
            for (String errore : errores) {
                System.out.println("- " + MENSAJES_ERROR[Integer.valueOf(errore)] + "\n");
            }
            if (errores[0].equals("5")) contrasenaValidada = true;
        } while (!contrasenaValidada);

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

    private static String[] validarContrasena(String contrasena) {
        char letra;
        String codigosError = "";
        if (contrasena.length() < LONGITUD_MAXIMA) {
            codigosError = codigosError.concat(ERROR_LONGITUD + " ");
        }
        if (contrasena.contains(" ")) {
            codigosError = codigosError.concat(ERROR_ESPACIOS + " ");
        }
        int i = 0;

        boolean hayNumero = false;
        boolean hayMayuscula = false;
        boolean hayMinuscula = false;
        do {
            letra = contrasena.charAt(i);
            if (Character.isDigit(letra) && !hayNumero) {
                hayNumero = true;
            }
            if (Character.isUpperCase(letra) && !hayMayuscula) {
                hayMayuscula = true;
            }
            if (Character.isLowerCase(letra) && !hayMinuscula) {
                hayMinuscula = true;
            }
            i++;
        } while (i < contrasena.length() && (!hayMayuscula || !hayMinuscula || !hayNumero));

        if (!hayNumero) codigosError = codigosError.concat(ERROR_NUMEROS + " ");
        if (!hayMayuscula) codigosError = codigosError.concat(ERROR_MAYUSCULAS + " ");
        if (!hayMinuscula) codigosError = codigosError.concat(ERROR_MINUSCULAS + " ");

        String[] errores = codigosError.split("\\s+");

        if (errores[0].isEmpty()) errores[0] = String.valueOf(CONTRASENA_VALIDADA);

        return errores;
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
