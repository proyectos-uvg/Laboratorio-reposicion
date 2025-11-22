package modelos;

/**
 * Clase que representa una canción en el sistema de reproducción.
 * Almacena información sobre nombre, duración, artista y género musical.
 *
 * @author Weslly Cabrera
 * @version 1.0
 * @since 2024-11-21
 */
public class Cancion {
    /**
     * Nombre o título de la canción.
     */
    private String nombre;

    /**
     * Duración de la canción en formato mm:ss.
     */
    private String duracion;

    /**
     * Nombre del artista o intérprete.
     */
    private String artista;

    /**
     * Género musical de la canción.
     */
    private String genero;

    /**
     * Constructor que inicializa una canción con todos sus atributos.
     *
     * @param nombre Nombre de la canción
     * @param duracion Duración en formato mm:ss
     * @param artista Artista de la canción
     * @param genero Género musical
     */
    public Cancion(String nombre, String duracion, String artista, String genero) {
        this.nombre = nombre;
        this.duracion = duracion;
        this.artista = artista;
        this.genero = genero;
    }

    /**
     * Obtiene el nombre de la canción.
     *
     * @return Nombre de la canción
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene la duración de la canción.
     *
     * @return Duración en formato mm:ss
     */
    public String getDuracion() {
        return duracion;
    }

    /**
     * Obtiene el nombre del artista.
     *
     * @return Nombre del artista
     */
    public String getArtista() {
        return artista;
    }

    /**
     * Obtiene el género musical.
     *
     * @return Género musical
     */
    public String getGenero() {
        return genero;
    }

    /**
     * Retorna una representación en texto de la canción.
     *
     * @return String con formato "nombre - artista (duración)"
     */
    @Override
    public String toString() {
        return nombre + " - " + artista + " (" + duracion + ")";
    }
}
