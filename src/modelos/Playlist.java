package modelos;

import java.util.ArrayList;

/**
 * Clase que representa una playlist de canciones.
 * Gestiona una colección de canciones y controla la navegación entre ellas.
 *
 * @author Weslly Cabrera
 * @version 1.0
 * @since 2024-11-21
 */
public class Playlist {
    /**
     * Nombre de la playlist.
     */
    private String nombre;

    /**
     * Lista de canciones que contiene la playlist.
     */
    private ArrayList<Cancion> canciones;

    /**
     * Índice de la canción actualmente seleccionada.
     */
    private int indiceActual;

    /**
     * Constructor que inicializa una playlist con un nombre.
     * La lista de canciones se inicializa vacía y el índice en 0.
     *
     * @param nombre Nombre de la playlist
     */
    public Playlist(String nombre) {
        this.nombre = nombre;
        this.canciones = new ArrayList<>();
        this.indiceActual = 0;
    }

    /**
     * Agrega una canción a la playlist.
     *
     * @param cancion Canción a agregar
     */
    public void agregarCancion(Cancion cancion) {
        canciones.add(cancion);
    }

    /**
     * Obtiene la canción actualmente seleccionada.
     *
     * @return Canción actual o null si la playlist está vacía
     */
    public Cancion getCancionActual() {
        if (canciones.isEmpty()) {
            return null;
        }
        return canciones.get(indiceActual);
    }

    /**
     * Avanza a la siguiente canción en la playlist.
     *
     * @return true si se pudo avanzar, false si ya era la última canción
     */
    public boolean siguiente() {
        if (indiceActual < canciones.size() - 1) {
            indiceActual++;
            return true;
        }
        return false;
    }

    /**
     * Retrocede a la canción anterior en la playlist.
     *
     * @return true si se pudo retroceder, false si ya era la primera canción
     */
    public boolean anterior() {
        if (indiceActual > 0) {
            indiceActual--;
            return true;
        }
        return false;
    }

    /**
     * Obtiene el nombre de la playlist.
     *
     * @return Nombre de la playlist
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene la lista completa de canciones.
     *
     * @return ArrayList con todas las canciones de la playlist
     */
    public ArrayList<Cancion> getCanciones() {
        return canciones;
    }

    /**
     * Obtiene el índice de la canción actual.
     *
     * @return Índice actual (0-based)
     */
    public int getIndiceActual() {
        return indiceActual;
    }

    /**
     * Obtiene el número total de canciones en la playlist.
     *
     * @return Total de canciones
     */
    public int getTotalCanciones() {
        return canciones.size();
    }
}
