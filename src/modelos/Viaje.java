package modelos;

/**
 * Clase que representa un viaje planificado en el modo productividad.
 * Almacena información sobre destino, fecha, hora y notas adicionales del viaje.
 * Esta funcionalidad es exclusiva de vehículos Clase A.
 *
 * @author Weslly Cabrera
 * @version 1.0
 * @since 2024-11-21
 */
public class Viaje {
    /**
     * Destino del viaje.
     */
    private String destino;

    /**
     * Fecha programada del viaje.
     */
    private String fecha;

    /**
     * Hora programada del viaje.
     */
    private String hora;

    /**
     * Notas adicionales sobre el viaje.
     */
    private String notas;

    /**
     * Constructor que inicializa un viaje con todos sus atributos.
     *
     * @param destino Destino del viaje
     * @param fecha Fecha del viaje
     * @param hora Hora del viaje
     * @param notas Notas adicionales
     */
    public Viaje(String destino, String fecha, String hora, String notas) {
        this.destino = destino;
        this.fecha = fecha;
        this.hora = hora;
        this.notas = notas;
    }

    /**
     * Obtiene el destino del viaje.
     *
     * @return Destino del viaje
     */
    public String getDestino() {
        return destino;
    }

    /**
     * Obtiene la fecha del viaje.
     *
     * @return Fecha del viaje
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * Obtiene la hora del viaje.
     *
     * @return Hora del viaje
     */
    public String getHora() {
        return hora;
    }

    /**
     * Obtiene las notas del viaje.
     *
     * @return Notas adicionales del viaje
     */
    public String getNotas() {
        return notas;
    }

    /**
     * Retorna una representación en texto del viaje.
     *
     * @return String con información del viaje
     */
    @Override
    public String toString() {
        return destino + " - " + fecha + " " + hora;
    }
}
