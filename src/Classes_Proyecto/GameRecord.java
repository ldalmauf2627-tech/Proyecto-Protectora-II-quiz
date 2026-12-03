package Classes_Proyecto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Almacena el registro estadístico de una partida completada.
 */
public class GameRecord {

    private String nombreUsuario;
    private LocalDateTime fechaHoraFin;
    private int aciertos;
    private int fallos;

    public GameRecord(String nombreUsuario, LocalDateTime fechaHoraFin, int aciertos, int fallos) {
        this.nombreUsuario = nombreUsuario;
        this.fechaHoraFin = fechaHoraFin;
        this.aciertos = aciertos;
        this.fallos = fallos;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public LocalDateTime getFechaHoraFin() {
        return fechaHoraFin;
    }

    public void setFechaHoraFin(LocalDateTime fechaHoraFin) {
        this.fechaHoraFin = fechaHoraFin;
    }

    public int getAciertos() {
        return aciertos;
    }

    public void setAciertos(int aciertos) {
        this.aciertos = aciertos;
    }

    public int getFallos() {
        return fallos;
    }

    public void setFallos(int fallos) {
        this.fallos = fallos;
    }

    /**
     * Devuelve la fecha y hora de finalización formateada de forma legible.
     */
    public String getFechaHoraFormateada() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return fechaHoraFin.format(formato);
    }

    @Override
    public String toString() {
        return String.format(
                "Jugador: %-15s | Fecha y hora: %s | Aciertos: %2d | Fallos: %2d",
                nombreUsuario, getFechaHoraFormateada(), aciertos, fallos
        );
    }
}