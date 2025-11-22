package modelos;

import enums.ModoOperacion;
import interfaces.IRadioClaseA;
import javax.swing.JOptionPane;

/**
 * Clase principal que representa el radio de un vehículo Mercedes-Benz Clase A.
 * Implementa la interface IRadioClaseA y coordina todos los modos de operación.
 * Gestiona el estado general del radio, volumen y delegación a modos específicos.
 *
 * @author Weslly Cabrera
 * @version 1.0
 * @since 2024-11-21
 */
public class Radio implements IRadioClaseA {
    /**
     * Indica si el radio está encendido.
     */
    private boolean encendido;

    /**
     * Nivel de volumen actual (0-10).
     */
    private int volumen;

    /**
     * Modo de operación actual del radio.
     */
    private ModoOperacion modoActual;

    /**
     * Instancia del modo radio para gestionar emisoras.
     */
    private ModoRadio modoRadio;

    /**
     * Instancia del modo reproducción para gestionar playlists.
     */
    private ModoReproduccion modoReproduccion;

    /**
     * Instancia del modo teléfono para gestionar llamadas.
     */
    private ModoTelefono modoTelefono;

    /**
     * Instancia del modo productividad para planificar viajes.
     */
    private ModoProductividad modoProductividad;

    /**
     * Volumen mínimo permitido.
     */
    private static final int VOLUMEN_MINIMO = 0;

    /**
     * Volumen máximo permitido.
     */
    private static final int VOLUMEN_MAXIMO = 10;

    /**
     * Constructor que inicializa el radio.
     * El radio inicia apagado, en modo MENU, volumen 5, y con todos los modos instanciados.
     */
    public Radio() {
        this.encendido = false;
        this.volumen = 5;
        this.modoActual = ModoOperacion.MENU;

        // Inicializar todos los modos
        this.modoRadio = new ModoRadio();
        this.modoReproduccion = new ModoReproduccion();
        this.modoTelefono = new ModoTelefono();
        this.modoProductividad = new ModoProductividad();
    }

    // ==================== MÉTODOS BÁSICOS ====================

    @Override
    public void encender() {
        if (!encendido) {
            encendido = true;
            modoActual = ModoOperacion.RADIO;
        }
    }

    @Override
    public void apagar() {
        if (!encendido) {
            return;
        }

        if (modoTelefono.hayLlamadaActiva()) {
            JOptionPane.showMessageDialog(null,
                "No puede apagar el radio durante una llamada activa.",
                "Llamada en curso",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        encendido = false;
        modoActual = ModoOperacion.MENU;
    }

    @Override
    public boolean estaEncendido() {
        return encendido;
    }

    @Override
    public void subirVolumen() {
        if (!encendido) {
            JOptionPane.showMessageDialog(null,
                "El radio está apagado. Enciéndalo para usar esta función.",
                "Radio apagado",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (volumen >= VOLUMEN_MAXIMO) {
            JOptionPane.showMessageDialog(null,
                "Volumen máximo alcanzado (" + VOLUMEN_MAXIMO + ").",
                "Volumen máximo",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        volumen++;
    }

    @Override
    public void bajarVolumen() {
        if (!encendido) {
            JOptionPane.showMessageDialog(null,
                "El radio está apagado. Enciéndalo para usar esta función.",
                "Radio apagado",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (volumen <= VOLUMEN_MINIMO) {
            JOptionPane.showMessageDialog(null,
                "Volumen mínimo alcanzado (" + VOLUMEN_MINIMO + ").",
                "Volumen mínimo",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        volumen--;
    }

    @Override
    public int getVolumen() {
        return volumen;
    }

    @Override
    public void cambiarModo(ModoOperacion modo) {
        if (!encendido) {
            JOptionPane.showMessageDialog(null,
                "El radio está apagado. Enciéndalo para usar esta función.",
                "Radio apagado",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (modoTelefono.hayLlamadaActiva()) {
            JOptionPane.showMessageDialog(null,
                "No puede cambiar de modo durante una llamada. Finalice la llamada primero.",
                "Llamada activa",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        this.modoActual = modo;
    }

    @Override
    public ModoOperacion getModoActual() {
        return modoActual;
    }

    /**
     * Obtiene la instancia del modo radio.
     *
     * @return ModoRadio
     */
    public ModoRadio getModoRadio() {
        return modoRadio;
    }

    /**
     * Obtiene la instancia del modo reproducción.
     *
     * @return ModoReproduccion
     */
    public ModoReproduccion getModoReproduccion() {
        return modoReproduccion;
    }

    /**
     * Obtiene la instancia del modo teléfono.
     *
     * @return ModoTelefono
     */
    public ModoTelefono getModoTelefono() {
        return modoTelefono;
    }

    /**
     * Obtiene la instancia del modo productividad.
     *
     * @return ModoProductividad
     */
    public ModoProductividad getModoProductividad() {
        return modoProductividad;
    }

    // ==================== MÉTODOS MODO RADIO ====================

    @Override
    public void cambiarBandaRadio() {
        if (!validarEstadoBasico()) return;
        modoRadio.cambiarBanda();
    }

    @Override
    public void subirFrecuencia() {
        if (!validarEstadoBasico()) return;
        modoRadio.subirFrecuencia();
    }

    @Override
    public void bajarFrecuencia() {
        if (!validarEstadoBasico()) return;
        modoRadio.bajarFrecuencia();
    }

    @Override
    public boolean guardarEmisora() {
        if (!validarEstadoBasico()) return false;
        return modoRadio.guardarEmisora();
    }

    @Override
    public void cargarEmisora(int posicion) {
        if (!validarEstadoBasico()) return;
        modoRadio.cargarEmisora(posicion);
    }

    @Override
    public String getInfoRadio() {
        return modoRadio.getInfoEstado();
    }

    // ==================== MÉTODOS MODO REPRODUCCIÓN ====================

    @Override
    public void seleccionarPlaylist(int indice) {
        if (!validarEstadoBasico()) return;
        modoReproduccion.seleccionarPlaylist(indice);
    }

    @Override
    public void siguienteCancion() {
        if (!validarEstadoBasico()) return;
        modoReproduccion.siguienteCancion();
    }

    @Override
    public void cancionAnterior() {
        if (!validarEstadoBasico()) return;
        modoReproduccion.cancionAnterior();
    }

    @Override
    public String getInfoReproduccion() {
        return modoReproduccion.getInfoEstado();
    }

    // ==================== MÉTODOS MODO TELÉFONO ====================

    @Override
    public void conectarTelefono(Telefono telefono) {
        if (!validarEstadoBasico()) return;
        modoTelefono.conectarTelefono(telefono);
    }

    @Override
    public void desconectarTelefono() {
        if (!validarEstadoBasico()) return;
        modoTelefono.desconectarTelefono();
    }

    @Override
    public void llamarContacto(Contacto contacto) {
        if (!validarEstadoBasico()) return;
        modoTelefono.llamar(contacto);
    }

    @Override
    public void finalizarLlamada() {
        if (!encendido) {
            JOptionPane.showMessageDialog(null,
                "El radio está apagado. Enciéndalo para usar esta función.",
                "Radio apagado",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        modoTelefono.finalizarLlamada();
    }

    @Override
    public boolean hayLlamadaActiva() {
        return modoTelefono.hayLlamadaActiva();
    }

    @Override
    public void cambiarModoAudio() {
        if (!encendido) {
            JOptionPane.showMessageDialog(null,
                "El radio está apagado. Enciéndalo para usar esta función.",
                "Radio apagado",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        modoTelefono.cambiarModoAudio();
    }

    @Override
    public String getInfoTelefono() {
        return modoTelefono.getInfoEstado();
    }

    // ==================== MÉTODOS MODO PRODUCTIVIDAD ====================

    @Override
    public boolean planificarViaje(String destino, String fecha, String hora, String notas) {
        if (!validarEstadoBasico()) return false;
        return modoProductividad.planificarViaje(destino, fecha, hora, notas);
    }

    @Override
    public String getInfoProductividad() {
        return modoProductividad.getInfoEstado();
    }

    // ==================== MÉTODO GENERAL ====================

    @Override
    public String getEstadoCompleto() {
        StringBuilder estado = new StringBuilder();

        estado.append("╔══════════════════════════════════════╗\n");
        estado.append("║   MERCEDES-BENZ CLASE A - RADIO     ║\n");
        estado.append("╚══════════════════════════════════════╝\n\n");

        if (!encendido) {
            estado.append("═══ RADIO APAGADO ═══\n\n");
            estado.append("Presione ENCENDER para iniciar el sistema.");
            return estado.toString();
        }

        estado.append("Estado: ENCENDIDO\n");
        estado.append("Volumen: ").append(volumen).append("/").append(VOLUMEN_MAXIMO).append("\n");
        estado.append("Modo actual: ").append(modoActual).append("\n\n");

        // Mostrar información del modo actual
        switch (modoActual) {
            case RADIO:
                estado.append(modoRadio.getInfoEstado());
                break;
            case REPRODUCCION:
                estado.append(modoReproduccion.getInfoEstado());
                break;
            case TELEFONO:
                estado.append(modoTelefono.getInfoEstado());
                break;
            case PRODUCTIVIDAD:
                estado.append(modoProductividad.getInfoEstado());
                break;
            case MENU:
                estado.append("══════════════════════════════════════\n");
                estado.append("   MENÚ PRINCIPAL\n");
                estado.append("══════════════════════════════════════\n\n");
                estado.append("Seleccione un modo de operación:\n");
                estado.append("• Radio\n");
                estado.append("• Reproducción\n");
                estado.append("• Teléfono\n");
                estado.append("• Productividad");
                break;
        }

        return estado.toString();
    }

    // ==================== MÉTODOS PRIVADOS DE VALIDACIÓN ====================

    /**
     * Valida que el radio esté encendido antes de ejecutar operaciones.
     *
     * @return true si el radio está encendido, false en caso contrario
     */
    private boolean validarEstadoBasico() {
        if (!encendido) {
            JOptionPane.showMessageDialog(null,
                "El radio está apagado. Enciéndalo para usar esta función.",
                "Radio apagado",
                JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}
