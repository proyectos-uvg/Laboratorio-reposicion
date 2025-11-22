package modelos;

import enums.BandaRadio;

/**
 * Clase que representa una emisora de radio.
 * Almacena información sobre la frecuencia, banda y nombre de una estación de radio.
 *
 * @author Weslly Cabrera
 * @version 1.0
 * @since 2024-11-21
 */
public class Emisora {
    /**
     * Frecuencia de la emisora (MHz para FM, KHz para AM).
     */
    private double frecuencia;

    /**
     * Banda de transmisión de la emisora (FM o AM).
     */
    private BandaRadio banda;

    /**
     * Nombre identificativo de la emisora.
     */
    private String nombre;

    /**
     * Constructor que inicializa una emisora con todos sus atributos.
     *
     * @param frecuencia Frecuencia de transmisión de la emisora
     * @param banda Banda de radio (FM o AM)
     * @param nombre Nombre de la emisora
     */
    public Emisora(double frecuencia, BandaRadio banda, String nombre) {
        this.frecuencia = frecuencia;
        this.banda = banda;
        this.nombre = nombre;
    }

    /**
     * Obtiene la frecuencia de la emisora.
     *
     * @return Frecuencia de la emisora
     */
    public double getFrecuencia() {
        return frecuencia;
    }

    /**
     * Obtiene la banda de radio de la emisora.
     *
     * @return Banda de radio (FM o AM)
     */
    public BandaRadio getBanda() {
        return banda;
    }

    /**
     * Obtiene el nombre de la emisora.
     *
     * @return Nombre de la emisora
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Retorna una representación en texto de la emisora.
     *
     * @return String con formato "frecuencia banda - nombre"
     */
    @Override
    public String toString() {
        return frecuencia + " " + banda + " - " + nombre;
    }
}
