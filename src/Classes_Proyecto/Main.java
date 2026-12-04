package Classes_Proyecto;

import Classes_Proyecto.QuizEngine;

import java.util.Scanner;
/**
 * Clase principal que controla el ciclo de ejecución del juego y muestra el resumen final.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        QuizEngine motorJuego = new QuizEngine();
        boolean seguirJugando = true;

        while (seguirJugando) {
            motorJuego.iniciarJuego();
            seguirJugando = preguntarJugarDeNuevo(scanner);
        }

        motorJuego.mostrarEstadisticas();
        System.out.println("¡Gracias por jugar y aprender sobre el cuidado responsable de las mascotas!");
        scanner.close();
    }

    /**
     * Pregunta al usuario si desea jugar otra partida o salir del programa...
     */
    private static boolean preguntarJugarDeNuevo(Scanner scanner) {
        while (true) {
            System.out.print("\n¿Quieres volver a jugar? (S/N): ");
            String respuesta = scanner.nextLine().trim().toUpperCase();

            if (respuesta.equals("S") || respuesta.equals("SI") || respuesta.equals("SÍ")) {
                return true;
            } else if (respuesta.equals("N") || respuesta.equals("NO")) {
                return false;
            } else {
                System.out.println("Error: Responde con 'S' para volver a jugar o 'N' para salir.");
            }
        }
    }
}