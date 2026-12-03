package Classes_Proyecto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Gestiona la lógica del cuestionario, validaciones de entrada, puntuación e historial de partidas.
 */
public class QuizEngine {

    private static final int MIN_PREGUNTAS = 5;

    // Mensajes de resultado fácilmente modificables según el tramo de porcentaje
    private static final String MENSAJE_BAJO =
            "¡No te desanimes! Cuidar de un animal requiere aprendizaje. Sigue practicando para convertirte en un gran protector de mascotas.";
    private static final String MENSAJE_MEDIO =
            "¡Buen trabajo! Ya conoces muchas cosas importantes sobre el bienestar animal, pero aún puedes aprender algunos detalles más.";
    private static final String MENSAJE_ALTO =
            "¡Excelente! Demuestras un gran respeto y conocimiento sobre la tenencia responsable y la adopción.";
    private static final String MENSAJE_PERFECTO =
            "¡PUNTUACIÓN PERFECTA! Eres un auténtico experto en bienestar animal y adopción responsable. ¡Enhorabuena!";

    private QuestionBank bancoPreguntas;
    private ArrayList<GameRecord> historialPartidas;
    private Scanner scanner;

    public QuizEngine() {
        this.bancoPreguntas = new QuestionBank();
        this.historialPartidas = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Ejecuta una partida completa del cuestionario y guarda su resultado en el historial.
     */
    public void iniciarJuego() {
        System.out.println("\n=======================================================");
        System.out.println("   QUIZ: TENENCIA RESPONSABLE Y ADOPCIÓN DE MASCOTAS");
        System.out.println("=======================================================");

        String nombreUsuario = pedirNombreUsuario();
        String categoriaElegida = seleccionarCategoria();
        int maxDisponibles = bancoPreguntas.contarPreguntasPorCategoria(categoriaElegida);
        int cantidadPreguntas = pedirCantidadPreguntas(maxDisponibles);

        Question[] preguntasPartida = bancoPreguntas.obtenerPreguntasAleatorias(categoriaElegida, cantidadPreguntas);

        int aciertos = 0;
        int fallos = 0;

        System.out.println("\n¡Comienza la partida para " + nombreUsuario + " en la categoría \"" + categoriaElegida + "\"!");

        for (int i = 0; i < preguntasPartida.length; i++) {
            System.out.println("\n--- Pregunta " + (i + 1) + " de " + preguntasPartida.length + " ---");
            if (hacerPregunta(preguntasPartida[i])) {
                aciertos++;
            } else {
                fallos++;
            }
        }

        mostrarResultadosFinales(aciertos, fallos);

        GameRecord registro = new GameRecord(nombreUsuario, LocalDateTime.now(), aciertos, fallos);
        historialPartidas.add(registro);
    }

    /**
     * Muestra por pantalla las estadísticas de todas las partidas jugadas en la sesión.
     */
    public void mostrarEstadisticas() {
        System.out.println("\n=======================================================");
        System.out.println("           ESTADÍSTICAS DE TODAS LAS PARTIDAS");
        System.out.println("=======================================================");

        if (historialPartidas.isEmpty()) {
            System.out.println("No se ha completado ninguna partida.");
        } else {
            for (int i = 0; i < historialPartidas.size(); i++) {
                System.out.println((i + 1) + ". " + historialPartidas.get(i).toString());
            }
        }
        System.out.println("=======================================================");
    }

    public ArrayList<GameRecord> getHistorialPartidas() {
        return historialPartidas;
    }

    private String pedirNombreUsuario() {
        String nombre = "";
        while (nombre.isEmpty()) {
            System.out.print("Introduce tu nombre de usuario: ");
            nombre = scanner.nextLine().trim();
            if (nombre.isEmpty()) {
                System.out.println("Error: El nombre de usuario no puede estar vacío.");
            }
        }
        return nombre;
    }

    private String seleccionarCategoria() {
        String[] categorias = bancoPreguntas.getCategorias();
        int seleccion = -1;

        while (seleccion < 1 || seleccion > categorias.length) {
            System.out.println("\nElige una temática:");
            for (int i = 0; i < categorias.length; i++) {
                System.out.println("  " + (i + 1) + ". " + categorias[i]);
            }
            System.out.print("Introduce el número de la categoría (1-" + categorias.length + "): ");

            String entrada = scanner.nextLine().trim();
            try {
                seleccion = Integer.parseInt(entrada);
                if (seleccion < 1 || seleccion > categorias.length) {
                    System.out.println("Error: Debes elegir un número entre 1 y " + categorias.length + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Entrada no válida. Introduce un número.");
            }
        }
        return categorias[seleccion - 1];
    }

    private int pedirCantidadPreguntas(int maxDisponible) {
        int cantidad = 0;

        while (cantidad < MIN_PREGUNTAS || cantidad > maxDisponible) {
            System.out.print("\n¿Cuántas preguntas quieres responder? (Mínimo " + MIN_PREGUNTAS + ", máximo " + maxDisponible + "): ");
            String entrada = scanner.nextLine().trim();
            try {
                cantidad = Integer.parseInt(entrada);
                if (cantidad < MIN_PREGUNTAS || cantidad > maxDisponible) {
                    System.out.println("Error: El número debe estar entre " + MIN_PREGUNTAS + " y " + maxDisponible + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor, introduce un número entero válido.");
            }
        }
        return cantidad;
    }

    private boolean hacerPregunta(Question pregunta) {
        pregunta.mostrarPregunta();
        char respuestaUsuario = leerRespuestaValida();

        if (pregunta.esRespuestaCorrecta(respuestaUsuario)) {
            System.out.println("¡Correcto!");
            return true;
        } else {
            System.out.println("Incorrecto.");
            return false;
        }
    }

    /**
     * Lee y valida que el usuario introduzca únicamente A, B o C (mayúscula o minúscula).
     */
    private char leerRespuestaValida() {
        while (true) {
            System.out.print("Tu respuesta (A, B o C): ");
            String entrada = scanner.nextLine().trim().toUpperCase();

            if (entrada.length() == 1) {
                char opcion = entrada.charAt(0);
                if (opcion == 'A' || opcion == 'B' || opcion == 'C') {
                    return opcion;
                }
            }
            System.out.println("Error: Respuesta no válida. Solo se permite A, B o C.");
        }
    }

    private double calcularPorcentaje(int aciertos, int total) {
        if (total == 0) {
            return 0.0;
        }
        return ((double) aciertos / total) * 100.0;
    }

    private String obtenerMensajeResultado(double porcentaje) {
        if (porcentaje == 100.0) {
            return MENSAJE_PERFECTO;
        } else if (porcentaje >= 67.0) {
            return MENSAJE_ALTO;
        } else if (porcentaje >= 34.0) {
            return MENSAJE_MEDIO;
        } else {
            return MENSAJE_BAJO;
        }
    }

    private void mostrarResultadosFinales(int aciertos, int fallos) {
        int total = aciertos + fallos;
        double porcentaje = calcularPorcentaje(aciertos, total);
        String mensaje = obtenerMensajeResultado(porcentaje);

        System.out.println("\n-------------------------------------------------------");
        System.out.println("                 RESULTADO DE LA PARTIDA");
        System.out.println("-------------------------------------------------------");
        System.out.println("Respuestas correctas:   " + aciertos);
        System.out.println("Respuestas incorrectas: " + fallos);
        System.out.printf("Porcentaje de acierto:  %.2f%%%n", porcentaje);
        System.out.println("\n" + mensaje);
        System.out.println("-------------------------------------------------------");
    }
}