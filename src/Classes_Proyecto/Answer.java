package Classes_Proyecto;
/**
 * Representa una opción de respuesta dentro de una pregunta del cuestionario.
 */
public class Answer {

    private char letra;
    private String texto;
    private boolean esCorrecta;

    public Answer(char letra, String texto, boolean esCorrecta) {
        this.letra = letra;
        this.texto = texto;
        this.esCorrecta = esCorrecta;
    }

    public char getLetra() {
        return letra;
    }

    public void setLetra(char letra) {
        this.letra = letra;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public boolean isEsCorrecta() {
        return esCorrecta;
    }

    public void setEsCorrecta(boolean esCorrecta) {
        this.esCorrecta = esCorrecta;
    }

    @Override
    public String toString() {
        return "  " + letra + ") " + texto;
    }
}