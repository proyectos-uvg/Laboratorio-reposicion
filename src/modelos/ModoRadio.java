package modelos;

import enums.BandaRadio;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 * Clase que gestiona el modo radio del sistema.
 * Permite sintonizar emisoras FM/AM, cambiar frecuencias y guardar emisoras favoritas.
 * Incluye emisoras precargadas para pruebas.
 *
 * @author Weslly Cabrera
 * @version 1.0
 * @since 2024-11-21
 */
public class ModoRadio {
    /**
     * Banda de radio actual (FM o AM).
     */
    private BandaRadio banda;

    /**
     * Frecuencia actual sintonizada.
     */
    private double frecuenciaActual;

    /**
     * Lista de emisoras guardadas en memoria (máximo 50).
     */
    private ArrayList<Emisora> emisorasGuardadas;

    /**
     * Emisora actualmente sintonizada (si corresponde a una guardada).
     */
    private Emisora emisoraActual;

    /**
     * Frecuencia mínima para banda FM (MHz).
     */
    private static final double FM_MIN = 87.5;

    /**
     * Frecuencia máxima para banda FM (MHz).
     */
    private static final double FM_MAX = 108.0;

    /**
     * Frecuencia mínima para banda AM (KHz).
     */
    private static final double AM_MIN = 530.0;

    /**
     * Frecuencia máxima para banda AM (KHz).
     */
    private static final double AM_MAX = 1610.0;

    /**
     * Capacidad máxima de emisoras guardadas.
     */
    private static final int MEMORIA_MAXIMA = 50;

    /**
     * Constructor que inicializa el modo radio.
     * Configura banda FM por defecto y precarga emisoras de prueba.
     */
    public ModoRadio() {
        this.banda = BandaRadio.FM;
        this.frecuenciaActual = 88.1;
        this.emisorasGuardadas = new ArrayList<>();
        this.emisoraActual = null;
        precargarEmisoras();
    }

    /**
     * Precarga emisoras FM y AM para pruebas del sistema.
     */
    private void precargarEmisoras() {
        // Emisoras FM precargadas
        emisorasGuardadas.add(new Emisora(88.1, BandaRadio.FM, "Radio Sonora"));
        emisorasGuardadas.add(new Emisora(92.3, BandaRadio.FM, "Emisoras Unidas"));
        emisorasGuardadas.add(new Emisora(95.5, BandaRadio.FM, "Radio Disney"));
        emisorasGuardadas.add(new Emisora(98.7, BandaRadio.FM, "Atmósfera"));
        emisorasGuardadas.add(new Emisora(102.9, BandaRadio.FM, "La Mega"));

        // Emisoras AM precargadas
        emisorasGuardadas.add(new Emisora(640.0, BandaRadio.AM, "Radio Punto"));
        emisorasGuardadas.add(new Emisora(730.0, BandaRadio.AM, "Sonora"));
        emisorasGuardadas.add(new Emisora(870.0, BandaRadio.AM, "TGW"));

        // Configurar emisora actual a la primera FM
        emisoraActual = emisorasGuardadas.get(0);
    }

    /**
     * Cambia entre las bandas FM y AM.
     * Ajusta la frecuencia al mínimo de la nueva banda.
     */
    public void cambiarBanda() {
        if (banda == BandaRadio.FM) {
            banda = BandaRadio.AM;
            frecuenciaActual = AM_MIN;
        } else {
            banda = BandaRadio.FM;
            frecuenciaActual = FM_MIN;
        }
        emisoraActual = null;
        verificarEmisoraActual();
    }

    /**
     * Incrementa la frecuencia en 0.5 unidades.
     * Valida que no exceda el límite máximo de la banda actual.
     */
    public void subirFrecuencia() {
        if (banda == BandaRadio.FM) {
            if (frecuenciaActual >= FM_MAX) {
                JOptionPane.showMessageDialog(null,
                    "Frecuencia máxima alcanzada (" + FM_MAX + " FM).",
                    "Límite alcanzado",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            frecuenciaActual = Math.round((frecuenciaActual + 0.5) * 10.0) / 10.0;
        } else {
            if (frecuenciaActual >= AM_MAX) {
                JOptionPane.showMessageDialog(null,
                    "Frecuencia máxima alcanzada (" + (int)AM_MAX + " AM).",
                    "Límite alcanzado",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            frecuenciaActual += 10.0;
        }
        verificarEmisoraActual();
    }

    /**
     * Reduce la frecuencia en 0.5 unidades.
     * Valida que no sea menor al límite mínimo de la banda actual.
     */
    public void bajarFrecuencia() {
        if (banda == BandaRadio.FM) {
            if (frecuenciaActual <= FM_MIN) {
                JOptionPane.showMessageDialog(null,
                    "Frecuencia mínima alcanzada (" + FM_MIN + " FM).",
                    "Límite alcanzado",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            frecuenciaActual = Math.round((frecuenciaActual - 0.5) * 10.0) / 10.0;
        } else {
            if (frecuenciaActual <= AM_MIN) {
                JOptionPane.showMessageDialog(null,
                    "Frecuencia mínima alcanzada (" + (int)AM_MIN + " AM).",
                    "Límite alcanzado",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            frecuenciaActual -= 10.0;
        }
        verificarEmisoraActual();
    }

    /**
     * Verifica si la frecuencia actual corresponde a una emisora guardada.
     * Actualiza emisoraActual si encuentra coincidencia.
     */
    private void verificarEmisoraActual() {
        emisoraActual = null;
        for (Emisora emisora : emisorasGuardadas) {
            if (emisora.getBanda() == banda &&
                Math.abs(emisora.getFrecuencia() - frecuenciaActual) < 0.01) {
                emisoraActual = emisora;
                break;
            }
        }
    }

    /**
     * Guarda la emisora actual en la memoria.
     * Valida que no se exceda la capacidad máxima de 50 emisoras.
     *
     * @return true si se guardó exitosamente, false si la memoria está llena
     */
    public boolean guardarEmisora() {
        if (emisorasGuardadas.size() >= MEMORIA_MAXIMA) {
            JOptionPane.showMessageDialog(null,
                "Memoria de emisoras llena (" + MEMORIA_MAXIMA + "/" + MEMORIA_MAXIMA +
                "). No se puede guardar más emisoras.",
                "Memoria llena",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Verificar si ya existe
        for (Emisora emisora : emisorasGuardadas) {
            if (emisora.getBanda() == banda &&
                Math.abs(emisora.getFrecuencia() - frecuenciaActual) < 0.01) {
                JOptionPane.showMessageDialog(null,
                    "Esta emisora ya está guardada en la posición " +
                    (emisorasGuardadas.indexOf(emisora) + 1) + ".",
                    "Emisora existente",
                    JOptionPane.INFORMATION_MESSAGE);
                return false;
            }
        }

        String nombre = "Emisora " + frecuenciaActual + " " + banda;
        Emisora nueva = new Emisora(frecuenciaActual, banda, nombre);
        emisorasGuardadas.add(nueva);
        emisoraActual = nueva;

        JOptionPane.showMessageDialog(null,
            "Emisora guardada exitosamente en posición " + emisorasGuardadas.size() + ".",
            "Emisora guardada",
            JOptionPane.INFORMATION_MESSAGE);
        return true;
    }

    /**
     * Carga una emisora guardada desde la memoria.
     *
     * @param posicion Posición en memoria (1-based)
     */
    public void cargarEmisora(int posicion) {
        if (posicion < 1 || posicion > emisorasGuardadas.size()) {
            JOptionPane.showMessageDialog(null,
                "Posición inválida. Seleccione una emisora guardada.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        Emisora emisora = emisorasGuardadas.get(posicion - 1);
        this.banda = emisora.getBanda();
        this.frecuenciaActual = emisora.getFrecuencia();
        this.emisoraActual = emisora;
    }

    /**
     * Obtiene la lista de emisoras guardadas.
     *
     * @return ArrayList con todas las emisoras guardadas
     */
    public ArrayList<Emisora> getEmisorasGuardadas() {
        return emisorasGuardadas;
    }

    /**
     * Obtiene la posición de la emisora actual en la memoria.
     *
     * @return Posición (1-based) o -1 si no está guardada
     */
    public int getPosicionEmisoraActual() {
        if (emisoraActual == null) {
            return -1;
        }
        return emisorasGuardadas.indexOf(emisoraActual) + 1;
    }

    /**
     * Obtiene la banda de radio actual.
     *
     * @return Banda actual (FM o AM)
     */
    public BandaRadio getBanda() {
        return banda;
    }

    /**
     * Obtiene la frecuencia actual.
     *
     * @return Frecuencia actual
     */
    public double getFrecuenciaActual() {
        return frecuenciaActual;
    }

    /**
     * Obtiene la emisora actualmente sintonizada.
     *
     * @return Emisora actual o null si no hay coincidencia
     */
    public Emisora getEmisoraActual() {
        return emisoraActual;
    }

    /**
     * Genera una cadena con el estado actual del modo radio.
     *
     * @return String con información de banda, frecuencia y emisora
     */
    public String getInfoEstado() {
        StringBuilder info = new StringBuilder();
        info.append("══════════════════════════════════════\n");
        info.append("   MODO RADIO\n");
        info.append("══════════════════════════════════════\n\n");
        info.append("Banda: ").append(banda).append("\n");

        if (banda == BandaRadio.FM) {
            info.append("Frecuencia: ").append(String.format("%.1f", frecuenciaActual)).append(" MHz\n");
        } else {
            info.append("Frecuencia: ").append((int)frecuenciaActual).append(" KHz\n");
        }

        if (emisoraActual != null) {
            info.append("Estación: ").append(emisoraActual.getNombre()).append("\n");
            int posicion = getPosicionEmisoraActual();
            if (posicion > 0) {
                info.append("Memoria: Posición ").append(posicion).append("\n");
            }
        } else {
            info.append("Estación: [Sin identificar]\n");
        }

        info.append("\nEmisoras guardadas: ").append(emisorasGuardadas.size())
            .append("/").append(MEMORIA_MAXIMA);

        return info.toString();
    }
}
