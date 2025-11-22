package modelos;

import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 * Clase que gestiona el modo productividad del sistema.
 * Permite planificar viajes con destino, fecha, hora y notas.
 * Esta funcionalidad es exclusiva de vehículos Clase A.
 *
 * @author Weslly Cabrera
 * @version 1.0
 * @since 2024-11-21
 */
public class ModoProductividad {
    /**
     * Lista de viajes planificados.
     */
    private ArrayList<Viaje> viajesPlaneados;

    /**
     * Viaje actualmente seleccionado para visualización.
     */
    private Viaje viajeActual;

    /**
     * Constructor que inicializa el modo productividad.
     * La lista de viajes inicia vacía.
     */
    public ModoProductividad() {
        this.viajesPlaneados = new ArrayList<>();
        this.viajeActual = null;
    }

    /**
     * Planifica un nuevo viaje.
     * Valida que destino, fecha y hora no estén vacíos.
     * Las notas son opcionales.
     *
     * @param destino Destino del viaje (obligatorio)
     * @param fecha Fecha del viaje (obligatorio)
     * @param hora Hora del viaje (obligatorio)
     * @param notas Notas adicionales (opcional)
     * @return true si se planificó exitosamente, false si faltan campos obligatorios
     */
    public boolean planificarViaje(String destino, String fecha, String hora, String notas) {
        // Validar campos obligatorios
        if (destino == null || destino.trim().isEmpty() ||
            fecha == null || fecha.trim().isEmpty() ||
            hora == null || hora.trim().isEmpty()) {

            JOptionPane.showMessageDialog(null,
                "Complete todos los campos obligatorios (destino, fecha, hora).",
                "Campos incompletos",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Si notas es null o vacío, usar cadena vacía
        if (notas == null) {
            notas = "";
        }

        // Crear y agregar viaje
        Viaje nuevoViaje = new Viaje(destino.trim(), fecha.trim(), hora.trim(), notas.trim());
        viajesPlaneados.add(nuevoViaje);

        JOptionPane.showMessageDialog(null,
            "Viaje planificado exitosamente.\n\n" +
            "Destino: " + destino + "\n" +
            "Fecha: " + fecha + "\n" +
            "Hora: " + hora,
            "Viaje planificado",
            JOptionPane.INFORMATION_MESSAGE);

        return true;
    }

    /**
     * Obtiene la lista de todos los viajes planificados.
     *
     * @return ArrayList con todos los viajes
     */
    public ArrayList<Viaje> getViajesPlaneados() {
        return viajesPlaneados;
    }

    /**
     * Obtiene el viaje actualmente seleccionado.
     *
     * @return Viaje actual o null si no hay selección
     */
    public Viaje getViajeActual() {
        return viajeActual;
    }

    /**
     * Selecciona un viaje de la lista para visualizar sus detalles.
     *
     * @param indice Índice del viaje (0-based)
     */
    public void seleccionarViaje(int indice) {
        if (indice < 0 || indice >= viajesPlaneados.size()) {
            JOptionPane.showMessageDialog(null,
                "Viaje inválido. Seleccione un viaje de la lista.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        this.viajeActual = viajesPlaneados.get(indice);
    }

    /**
     * Elimina un viaje de la lista de planificados.
     *
     * @param indice Índice del viaje a eliminar (0-based)
     */
    public void eliminarViaje(int indice) {
        if (indice < 0 || indice >= viajesPlaneados.size()) {
            JOptionPane.showMessageDialog(null,
                "Viaje inválido. Seleccione un viaje de la lista.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        Viaje viaje = viajesPlaneados.get(indice);
        viajesPlaneados.remove(indice);

        if (viajeActual == viaje) {
            viajeActual = null;
        }

        JOptionPane.showMessageDialog(null,
            "Viaje eliminado exitosamente.",
            "Viaje eliminado",
            JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Genera una cadena con el estado actual del modo productividad.
     *
     * @return String con información de viajes planificados
     */
    public String getInfoEstado() {
        StringBuilder info = new StringBuilder();
        info.append("══════════════════════════════════════\n");
        info.append("   MODO PRODUCTIVIDAD\n");
        info.append("══════════════════════════════════════\n\n");

        if (viajesPlaneados.isEmpty()) {
            info.append("No hay viajes planificados.\n\n");
            info.append("Planifique un viaje ingresando:\n");
            info.append("• Destino\n");
            info.append("• Fecha\n");
            info.append("• Hora\n");
            info.append("• Notas (opcional)");
        } else {
            info.append("Viajes planificados: ").append(viajesPlaneados.size()).append("\n\n");

            if (viajeActual != null) {
                info.append("═══ VIAJE SELECCIONADO ═══\n\n");
                info.append("Destino: ").append(viajeActual.getDestino()).append("\n");
                info.append("Fecha: ").append(viajeActual.getFecha()).append("\n");
                info.append("Hora: ").append(viajeActual.getHora()).append("\n");

                if (viajeActual.getNotas() != null && !viajeActual.getNotas().trim().isEmpty()) {
                    info.append("Notas: ").append(viajeActual.getNotas());
                } else {
                    info.append("Notas: (sin notas)");
                }
            } else {
                info.append("Seleccione un viaje para ver sus detalles.");
            }
        }

        return info.toString();
    }
}
