package modelos;

import enums.EstadoTelefono;
import enums.ModoAudio;
import javax.swing.JOptionPane;

/**
 * Clase que gestiona el modo teléfono del sistema.
 * Permite conectar teléfonos, gestionar llamadas y cambiar modo de audio.
 * Incluye contactos precargados para pruebas.
 * El cambio de modo de audio es exclusivo de vehículos Clase A.
 *
 * @author Weslly Cabrera
 * @version 1.0
 * @since 2024-11-21
 */
public class ModoTelefono {
    /**
     * Teléfono conectado al sistema del vehículo.
     */
    private Telefono telefono;

    /**
     * Estado actual del teléfono (desconectado, conectado, en llamada).
     */
    private EstadoTelefono estadoTelefono;

    /**
     * Contacto con el que se mantiene la llamada activa.
     */
    private Contacto contactoEnLlamada;

    /**
     * Modo de audio durante llamada (speaker o auriculares).
     */
    private ModoAudio modoAudio;

    /**
     * Constructor que inicializa el modo teléfono.
     * El teléfono inicia desconectado y se precargan contactos de prueba.
     */
    public ModoTelefono() {
        this.telefono = null;
        this.estadoTelefono = EstadoTelefono.DESCONECTADO;
        this.contactoEnLlamada = null;
        this.modoAudio = ModoAudio.SPEAKER;
        precargarTelefono();
    }

    /**
     * Precarga un teléfono con contactos para pruebas del sistema.
     */
    private void precargarTelefono() {
        this.telefono = new Telefono();

        // Contactos precargados
        telefono.agregarContacto(new Contacto("María García", "+502 1234-5678"));
        telefono.agregarContacto(new Contacto("Juan Pérez", "+502 2345-6789"));
        telefono.agregarContacto(new Contacto("Ana López", "+502 3456-7890"));
        telefono.agregarContacto(new Contacto("Carlos Rodríguez", "+502 4567-8901"));
        telefono.agregarContacto(new Contacto("Laura Martínez", "+502 5678-9012"));
    }

    /**
     * Conecta un teléfono al sistema del vehículo.
     *
     * @param tel Teléfono a conectar
     */
    public void conectarTelefono(Telefono tel) {
        if (tel == null) {
            return;
        }
        this.telefono = tel;
        this.telefono.conectar();
        this.estadoTelefono = EstadoTelefono.CONECTADO_IDLE;

        JOptionPane.showMessageDialog(null,
            "Teléfono conectado exitosamente.",
            "Conexión exitosa",
            JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Desconecta el teléfono del sistema del vehículo.
     * No se puede desconectar si hay llamada activa.
     */
    public void desconectarTelefono() {
        if (hayLlamadaActiva()) {
            JOptionPane.showMessageDialog(null,
                "No puede desconectar el teléfono durante una llamada. Finalice la llamada primero.",
                "Llamada activa",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (telefono != null) {
            telefono.desconectar();
        }
        this.estadoTelefono = EstadoTelefono.DESCONECTADO;

        JOptionPane.showMessageDialog(null,
            "Teléfono desconectado.",
            "Desconexión exitosa",
            JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Obtiene el teléfono conectado.
     *
     * @return Teléfono actual o null si no hay conectado
     */
    public Telefono getTelefono() {
        return telefono;
    }

    /**
     * Verifica si hay un teléfono conectado.
     *
     * @return true si hay teléfono conectado, false en caso contrario
     */
    public boolean estaConectado() {
        return estadoTelefono != EstadoTelefono.DESCONECTADO;
    }

    /**
     * Realiza una llamada a un contacto.
     * Valida que haya teléfono conectado.
     *
     * @param contacto Contacto a llamar
     */
    public void llamar(Contacto contacto) {
        if (!estaConectado()) {
            JOptionPane.showMessageDialog(null,
                "Debe conectar un teléfono primero.",
                "Teléfono no conectado",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (contacto == null) {
            JOptionPane.showMessageDialog(null,
                "Debe seleccionar un contacto para llamar.",
                "Sin contacto",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        this.estadoTelefono = EstadoTelefono.EN_LLAMADA;
        this.contactoEnLlamada = contacto;
        this.modoAudio = ModoAudio.SPEAKER;

        JOptionPane.showMessageDialog(null,
            "Llamando a " + contacto.getNombre() + "...",
            "Llamada iniciada",
            JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Finaliza la llamada activa.
     */
    public void finalizarLlamada() {
        if (!hayLlamadaActiva()) {
            JOptionPane.showMessageDialog(null,
                "No hay llamada activa para finalizar.",
                "Sin llamada",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        this.estadoTelefono = EstadoTelefono.CONECTADO_IDLE;
        this.contactoEnLlamada = null;

        JOptionPane.showMessageDialog(null,
            "Llamada finalizada.",
            "Llamada terminada",
            JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Verifica si hay una llamada activa.
     *
     * @return true si hay llamada activa, false en caso contrario
     */
    public boolean hayLlamadaActiva() {
        return estadoTelefono == EstadoTelefono.EN_LLAMADA;
    }

    /**
     * Obtiene el contacto con el que se mantiene la llamada activa.
     *
     * @return Contacto en llamada o null si no hay llamada
     */
    public Contacto getContactoEnLlamada() {
        return contactoEnLlamada;
    }

    /**
     * Cambia el modo de audio entre SPEAKER y AURICULARES.
     * Solo disponible durante llamada activa.
     * Esta funcionalidad es exclusiva de vehículos Clase A.
     */
    public void cambiarModoAudio() {
        if (!hayLlamadaActiva()) {
            JOptionPane.showMessageDialog(null,
                "Solo puede cambiar el modo de audio durante una llamada.",
                "Sin llamada activa",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (modoAudio == ModoAudio.SPEAKER) {
            modoAudio = ModoAudio.AURICULARES;
        } else {
            modoAudio = ModoAudio.SPEAKER;
        }

        JOptionPane.showMessageDialog(null,
            "Modo de audio cambiado a: " + modoAudio,
            "Audio cambiado",
            JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Obtiene el modo de audio actual.
     *
     * @return Modo de audio (SPEAKER o AURICULARES)
     */
    public ModoAudio getModoAudio() {
        return modoAudio;
    }

    /**
     * Obtiene el estado actual del teléfono.
     *
     * @return Estado del teléfono
     */
    public EstadoTelefono getEstadoTelefono() {
        return estadoTelefono;
    }

    /**
     * Genera una cadena con el estado actual del modo teléfono.
     *
     * @return String con información del teléfono y llamada
     */
    public String getInfoEstado() {
        StringBuilder info = new StringBuilder();
        info.append("══════════════════════════════════════\n");
        info.append("   MODO TELÉFONO\n");
        info.append("══════════════════════════════════════\n\n");

        info.append("Estado: ");
        switch (estadoTelefono) {
            case DESCONECTADO:
                info.append("Teléfono no conectado\n");
                info.append("\nConecte un teléfono para acceder a contactos y realizar llamadas.");
                break;

            case CONECTADO_IDLE:
                info.append("Teléfono conectado\n");
                if (telefono != null) {
                    info.append("Contactos disponibles: ").append(telefono.getContactos().size());
                }
                break;

            case EN_LLAMADA:
                info.append("En llamada\n\n");
                if (contactoEnLlamada != null) {
                    info.append("Contacto: ").append(contactoEnLlamada.getNombre()).append("\n");
                    info.append("Número: ").append(contactoEnLlamada.getTelefono()).append("\n");
                }
                info.append("Modo audio: ").append(modoAudio);
                break;
        }

        return info.toString();
    }
}
