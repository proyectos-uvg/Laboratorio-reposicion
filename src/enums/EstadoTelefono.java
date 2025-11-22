package enums;

/**
 * Enumeración que representa los estados posibles del teléfono en el sistema.
 * Define las diferentes condiciones de conexión y actividad del teléfono.
 *
 * @author Weslly Cabrera
 * @version 1.0
 * @since 2024-11-21
 */
public enum EstadoTelefono {
    /**
     * Teléfono no conectado al sistema del vehículo.
     */
    DESCONECTADO,

    /**
     * Teléfono conectado pero sin llamada activa.
     */
    CONECTADO_IDLE,

    /**
     * Teléfono en llamada activa.
     */
    EN_LLAMADA
}
