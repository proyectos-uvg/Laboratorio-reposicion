package enums;

/**
 * Enumeración que representa los diferentes modos de operación del radio Mercedes-Benz.
 * Define los estados en los que puede estar el sistema del vehículo.
 *
 * @author Weslly Cabrera
 * @version 1.0
 * @since 2024-11-21
 */
public enum ModoOperacion {
    /**
     * Modo menú principal del sistema.
     */
    MENU,

    /**
     * Modo radio para sintonizar emisoras FM/AM.
     */
    RADIO,

    /**
     * Modo reproducción de música desde playlists.
     */
    REPRODUCCION,

    /**
     * Modo teléfono para gestionar llamadas y contactos.
     */
    TELEFONO,

    /**
     * Modo productividad para planificar viajes (exclusivo Clase A).
     */
    PRODUCTIVIDAD
}
