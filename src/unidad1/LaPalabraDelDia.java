package unidad1;

import java.util.Random;
import java.util.Scanner;

public class LaPalabraDelDia {
    static final int MAX_INTENTOS = 5;
    static final Random random = new Random();
    static final Scanner sc = new Scanner(System.in);
    static final String VERDE = "\u001b[32m";
    static final String AMARELO = "\u001b[33m";
    static final String RESET = "\u001B[0m";
    static final String[] DICCIONARIO = {
            "abrir", "actor", "ahora", "aislar", "aleta", "amigo", "anillo", "arbol", "arena", "avion", "bajar", "banco", "barco", "besar", "bolsa", "bruja", "bueno", "burro", "caber", "cable", "calle", "campo", "canto", "carne", "carta",
            "casco", "causa", "cerca", "cielo", "clase", "clima", "cobre", "comer", "copia", "corte", "culpa", "curso", "dados", "danza", "datos", "debil", "deber", "dedos", "dejar", "dulce", "duena", "ellos", "entre", "epoca", "error",
            "falda", "fatal", "fecha", "feliz", "fiera", "firma", "flaco", "flora", "forma", "fruta", "fuego", "fuera", "fuerte", "gafas", "gallo", "ganar", "gente", "globo", "golpe", "gordo", "gracia", "grado", "grano", "grave", "grito",
            "grupo", "guapo", "hacer", "hielo", "hogar", "hoyos", "hueso", "huevo", "ideas", "joven", "judio", "juego", "jugar", "junto", "justo", "labio", "lacio", "largo", "latir", "lejos", "lento", "letra", "libro", "light", "lindo",
            "lista", "llave", "llena", "lleno", "lluvia", "lugar", "lunes", "madre", "mages", "mango", "mapas", "marca", "mente", "mesas", "miedo", "mismo", "mocos", "moler", "monte", "morir", "mucho", "mundo", "museo", "nadar", "negro",
            "nieve", "noche", "norte", "notas", "nuevo", "obras", "olvido", "ondas", "orden", "otoño", "padre", "pagar", "palma", "panes", "papel", "parte", "pasar", "patio", "pausa", "pecho", "pedir", "pelea", "pelos", "perro",
            "piano", "piedra", "pilas", "pisos", "plata", "playa", "plaza", "pobre", "poder", "polvo", "poner", "postre", "prado", "presa", "prisa", "pulpo", "queso", "quien", "radio", "rapaz", "rayos", "recto", "reina", "reloj", "rubio",
            "ruido", "rumbo", "sabio", "sacar", "salir", "salsa", "salud", "salto", "sanar", "sapos", "secar", "sello", "selva", "sepia", "serio", "siete", "signo", "sitio", "sobre", "sofas", "suave", "suelo", "sueno", "super", "tabla",
            "tarde", "techo", "tecla", "tejer", "tenis", "tiene", "tierra", "tigre", "tinta", "tipos", "tocar", "todos", "torre", "trigo", "tuyos", "unico", "unido", "usted", "vacas", "valer", "vamos", "vasos", "veces", "velas", "vemos",
            "venta", "verde", "video", "viejo", "viaje", "vidas", "vinos", "viral", "visto", "vivir", "volar", "votar", "yerba", "zorro"
    };

    static void main() {
        String[] tablero = new String[MAX_INTENTOS];
        String palabraSecreta;
        int numIntentos = 0;

        palabraSecreta = escogerPalabra();

        do {
            mostrarTablero(tablero, palabraSecreta, numIntentos, false);
            tablero[numIntentos] = leerIntento(numIntentos);
            numIntentos++;
        } while (!juegoFinalizado(palabraSecreta, tablero, numIntentos));
    }

    private static String escogerPalabra() {
        return LaPalabraDelDia.DICCIONARIO[random.nextInt(0, LaPalabraDelDia.DICCIONARIO.length)].toUpperCase();
    }

    private static void mostrarTablero(String[] tablero, String palabraSecreta, int intentos, boolean juegoTerminado) {
        System.out.println("           ADIVINA");
        System.out.println("      LA PALABRA DEL DÍA");
        for (int i = 0; i < intentos; i++) {
            mostrarIntento(tablero[i], palabraSecreta);
            System.out.println();
        }
        if (!juegoTerminado) {
            System.out.println("          _ _ _ _ _");
        }
        System.out.println();
    }

    private static void mostrarIntento(String palabraIntento, String palabraSecreta) {
        String color;
        char letra;
        System.out.print("          ");
        for (int i = 0; i < palabraIntento.length(); i++) {
            letra = palabraIntento.charAt(i);
            color = calcularColor(palabraIntento, palabraSecreta, i);
            System.out.print(color + letra + " " + RESET);
        }
    }

    private static String calcularColor(String palabraIntento, String palabraSecreta, int posicion) {
        int contSecreta, contIntento;
        String letra = palabraIntento.substring(posicion, posicion + 1);
        if (palabraSecreta.substring(posicion, posicion + 1).equals(letra)) {
            return VERDE;
        } else if (!palabraSecreta.contains(letra)) {
            return RESET;
        } else {
            contSecreta = palabraSecreta.length() - palabraSecreta.replaceAll(letra, "").length();
            contIntento = palabraIntento.substring(posicion).length() - palabraIntento.substring(posicion).replaceAll(letra, "").length();
            if (contIntento <= contSecreta) {
                return AMARELO;
            }
        }
        return RESET;
    }

    private static String leerIntento(int numIntentos) {
        String intento;
        do {
            System.out.println("Intento " + (numIntentos + 1) + "?");
            intento = sc.nextLine();
        } while (intento.length() != 5);
        return intento.toUpperCase();
    }

    private static boolean juegoFinalizado(String palabraSecreta, String[] tablero, int numIntentos) {
        if (palabraSecreta.equals(tablero[numIntentos - 1])) {
            mostrarTablero(tablero, palabraSecreta, numIntentos, true);
            System.out.println("Enhorabuena! Ganaste!");
            return true;
        } else if (numIntentos == MAX_INTENTOS) {
            mostrarTablero(tablero, palabraSecreta, numIntentos, true);
            System.out.println("Lo sentimos! Has perdido!");
            return true;
        }
        return false;
    }

}


