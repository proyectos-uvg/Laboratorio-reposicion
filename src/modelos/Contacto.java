package modelos;

/**
 * Clase que representa un contacto telefónico.
 * Almacena información básica de nombre y número de teléfono.
 *
 * @author Weslly Cabrera
 * @version 1.0
 * @since 2024-11-21
 */
public class Contacto {
    /**
     * Nombre completo del contacto.
     */
    private String nombre;

    /**
     * Número de teléfono del contacto.
     */
    private String telefono;

    /**
     * Constructor que inicializa un contacto con nombre y teléfono.
     *
     * @param nombre Nombre del contacto
     * @param telefono Número de teléfono
     */
    public Contacto(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    /**
     * Obtiene el nombre del contacto.
     *
     * @return Nombre del contacto
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el número de teléfono del contacto.
     *
     * @return Número de teléfono
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Retorna una representación en texto del contacto.
     *
     * @return String con formato "nombre - telefono"
     */
    @Override
    public String toString() {
        return nombre + " - " + telefono;
    }
}
