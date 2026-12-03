package Classes_Proyecto;
/**
 * Representa una pregunta del cuestionario con su categoría y sus tres opciones de respuesta.
 */
public class Question {

    private String enunciado;
    private String categoria;
    private Answer[] respuestas;

    public Question(String enunciado, String categoria, Answer[] respuestas) {
        this.enunciado = enunciado;
        this.categoria = categoria;
        this.respuestas = respuestas;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public void setEnunciado(String enunciado) {
        this.enunciado = enunciado;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Answer[] getRespuestas() {
        return respuestas;
    }

    public void setRespuestas(Answer[] respuestas) {
        this.respuestas = respuestas;
    }

    /**
     * Comprueba si la letra elegida por el usuario corresponde a la respuesta correcta.
     */
    public boolean esRespuestaCorrecta(char opcionElegida) {
        char opcionNormalizada = Character.toUpperCase(opcionElegida);
        for (Answer respuesta : respuestas) {
            if (respuesta.getLetra() == opcionNormalizada) {
                return respuesta.isEsCorrecta();
            }
        }
        return false;
    }

    /**
     * Muestra por consola el enunciado de la pregunta y sus opciones.
     */
    public void mostrarPregunta() {
        System.out.println("\n" + enunciado);
        for (Answer respuesta : respuestas) {
            System.out.println(respuesta.toString());
        }
    }
}
