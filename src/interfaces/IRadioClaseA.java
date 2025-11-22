package interfaces;

import enums.ModoOperacion;
import modelos.Contacto;
import modelos.Telefono;

/**
 * Interface que define el contrato para radios de vehículos Mercedes-Benz Clase A.
 * Incluye funcionalidades de radio, reproducción, teléfono y productividad.
 * Esta interface permite el polimorfismo e intercambiabilidad de implementaciones.
 *
 * @author Weslly Cabrera
 * @version 1.0
 * @since 2024-11-21
 */
public interface IRadioClaseA {

    // ==================== MÉTODOS BÁSICOS ====================

    /**
     * Enciende el radio del vehículo.
     */
    void encender();

    /**
     * Apaga el radio del vehículo.
     * No se puede apagar si hay una llamada activa.
     */
    void apagar();

    /**
     * Verifica si el radio está encendido.
     *
     * @return true si el radio está encendido, false en caso contrario
     */
    boolean estaEncendido();

    /**
     * Incrementa el volumen del radio en 1 unidad.
     * El volumen máximo es 10.
     */
    void subirVolumen();

    /**
     * Reduce el volumen del radio en 1 unidad.
     * El volumen mínimo es 0.
     */
    void bajarVolumen();

    /**
     * Obtiene el nivel actual de volumen.
     *
     * @return Volumen actual (0-10)
     */
    int getVolumen();

    /**
     * Cambia el modo de operación del radio.
     * No se puede cambiar durante una llamada activa.
     *
     * @param modo Modo de operación deseado
     */
    void cambiarModo(ModoOperacion modo);

    /**
     * Obtiene el modo de operación actual.
     *
     * @return Modo de operación activo
     */
    ModoOperacion getModoActual();

    // ==================== MÉTODOS MODO RADIO ====================

    /**
     * Cambia entre las bandas FM y AM.
     */
    void cambiarBandaRadio();

    /**
     * Incrementa la frecuencia de radio en 0.5 unidades.
     * Valida límites de la banda actual.
     */
    void subirFrecuencia();

    /**
     * Reduce la frecuencia de radio en 0.5 unidades.
     * Valida límites de la banda actual.
     */
    void bajarFrecuencia();

    /**
     * Guarda la emisora actual en la memoria.
     * La memoria tiene capacidad para 50 emisoras.
     *
     * @return true si se guardó exitosamente, false si la memoria está llena
     */
    boolean guardarEmisora();

    /**
     * Carga una emisora guardada desde la memoria.
     *
     * @param posicion Posición en memoria (1-50)
     */
    void cargarEmisora(int posicion);

    /**
     * Obtiene información del estado actual del modo radio.
     *
     * @return String con información de banda, frecuencia y emisora
     */
    String getInfoRadio();

    // ==================== MÉTODOS MODO REPRODUCCIÓN ====================

    /**
     * Selecciona una playlist para reproducir.
     *
     * @param indice Índice de la playlist (0-based)
     */
    void seleccionarPlaylist(int indice);

    /**
     * Avanza a la siguiente canción de la playlist.
     * Valida que no sea la última canción.
     */
    void siguienteCancion();

    /**
     * Retrocede a la canción anterior de la playlist.
     * Valida que no sea la primera canción.
     */
    void cancionAnterior();

    /**
     * Obtiene información del estado actual del modo reproducción.
     *
     * @return String con información de la canción actual
     */
    String getInfoReproduccion();

    // ==================== MÉTODOS MODO TELÉFONO ====================

    /**
     * Conecta un teléfono al sistema del vehículo.
     *
     * @param telefono Teléfono a conectar
     */
    void conectarTelefono(Telefono telefono);

    /**
     * Desconecta el teléfono del sistema del vehículo.
     */
    void desconectarTelefono();

    /**
     * Realiza una llamada a un contacto.
     * Requiere teléfono conectado.
     *
     * @param contacto Contacto a llamar
     */
    void llamarContacto(Contacto contacto);

    /**
     * Finaliza la llamada activa.
     */
    void finalizarLlamada();

    /**
     * Verifica si hay una llamada activa.
     *
     * @return true si hay llamada activa, false en caso contrario
     */
    boolean hayLlamadaActiva();

    /**
     * Cambia el modo de audio entre SPEAKER y AURICULARES.
     * Solo disponible durante llamada activa.
     */
    void cambiarModoAudio();

    /**
     * Obtiene información del estado actual del modo teléfono.
     *
     * @return String con información del teléfono y llamada
     */
    String getInfoTelefono();

    // ==================== MÉTODOS MODO PRODUCTIVIDAD ====================

    /**
     * Planifica un nuevo viaje.
     * Requiere destino, fecha y hora obligatorios.
     *
     * @param destino Destino del viaje
     * @param fecha Fecha del viaje
     * @param hora Hora del viaje
     * @param notas Notas adicionales (opcional)
     * @return true si se planificó exitosamente, false si faltan datos
     */
    boolean planificarViaje(String destino, String fecha, String hora, String notas);

    /**
     * Obtiene información del estado actual del modo productividad.
     *
     * @return String con información de viajes planificados
     */
    String getInfoProductividad();

    // ==================== MÉTODO GENERAL ====================

    /**
     * Obtiene el estado completo del radio para mostrar en el display.
     * Incluye información de modo actual, volumen y detalles específicos del modo.
     *
     * @return String con el estado completo del radio
     */
    String getEstadoCompleto();
}
