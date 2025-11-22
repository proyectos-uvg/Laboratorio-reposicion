package modelos;

import java.util.ArrayList;

/**
 * Clase que representa un teléfono móvil conectado al sistema del vehículo.
 * Gestiona el estado de conexión y la lista de contactos del teléfono.
 *
 * @author Weslly Cabrera
 * @version 1.0
 * @since 2024-11-21
 */
public class Telefono {
    /**
     * Indica si el teléfono está conectado al sistema del vehículo.
     */
    private boolean conectado;

    /**
     * Lista de contactos almacenados en el teléfono.
     */
    private ArrayList<Contacto> contactos;

    /**
     * Constructor que inicializa un teléfono.
     * Por defecto el teléfono inicia desconectado con lista de contactos vacía.
     */
    public Telefono() {
        this.conectado = false;
        this.contactos = new ArrayList<>();
    }

    /**
     * Conecta el teléfono al sistema del vehículo.
     */
    public void conectar() {
        this.conectado = true;
    }

    /**
     * Desconecta el teléfono del sistema del vehículo.
     */
    public void desconectar() {
        this.conectado = false;
    }

    /**
     * Verifica si el teléfono está conectado.
     *
     * @return true si está conectado, false en caso contrario
     */
    public boolean estaConectado() {
        return conectado;
    }

    /**
     * Obtiene la lista de contactos del teléfono.
     *
     * @return ArrayList con todos los contactos
     */
    public ArrayList<Contacto> getContactos() {
        return contactos;
    }

    /**
     * Agrega un contacto a la lista del teléfono.
     *
     * @param contacto Contacto a agregar
     */
    public void agregarContacto(Contacto contacto) {
        contactos.add(contacto);
    }
}
