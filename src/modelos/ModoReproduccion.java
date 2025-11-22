package modelos;

import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 * Clase que gestiona el modo reproducción de música del sistema.
 * Permite seleccionar playlists y navegar entre canciones.
 * Incluye playlists precargadas para pruebas.
 *
 * @author Weslly Cabrera
 * @version 1.0
 * @since 2024-11-21
 */
public class ModoReproduccion {
    /**
     * Lista de playlists disponibles en el sistema.
     */
    private ArrayList<Playlist> playlists;

    /**
     * Playlist actualmente seleccionada para reproducción.
     */
    private Playlist playlistActual;

    /**
     * Índice de la playlist actual en la lista de playlists.
     */
    private int indicePlaylistActual;

    /**
     * Constructor que inicializa el modo reproducción.
     * Precarga playlists de prueba con canciones.
     */
    public ModoReproduccion() {
        this.playlists = new ArrayList<>();
        this.playlistActual = null;
        this.indicePlaylistActual = -1;
        precargarPlaylists();
    }

    /**
     * Precarga playlists con canciones para pruebas del sistema.
     */
    private void precargarPlaylists() {
        // Playlist 1: Rock Clásico
        Playlist rockClasico = new Playlist("Rock Clásico");
        rockClasico.agregarCancion(new Cancion("Bohemian Rhapsody", "5:55", "Queen", "Rock"));
        rockClasico.agregarCancion(new Cancion("Stairway to Heaven", "8:02", "Led Zeppelin", "Rock"));
        rockClasico.agregarCancion(new Cancion("Hotel California", "6:30", "Eagles", "Rock"));
        playlists.add(rockClasico);

        // Playlist 2: Pop Hits
        Playlist popHits = new Playlist("Pop Hits");
        popHits.agregarCancion(new Cancion("Blinding Lights", "3:20", "The Weeknd", "Pop"));
        popHits.agregarCancion(new Cancion("Levitating", "3:23", "Dua Lipa", "Pop"));
        popHits.agregarCancion(new Cancion("Shape of You", "3:53", "Ed Sheeran", "Pop"));
        playlists.add(popHits);

        // Playlist 3: Electrónica
        Playlist electronica = new Playlist("Electrónica");
        electronica.agregarCancion(new Cancion("Faded", "3:32", "Alan Walker", "Electronic"));
        electronica.agregarCancion(new Cancion("Titanium", "4:05", "David Guetta", "Electronic"));
        electronica.agregarCancion(new Cancion("Wake Me Up", "4:09", "Avicii", "Electronic"));
        playlists.add(electronica);
    }

    /**
     * Selecciona una playlist para reproducir.
     * Reinicia el índice de canción al inicio de la playlist.
     *
     * @param indice Índice de la playlist (0-based)
     */
    public void seleccionarPlaylist(int indice) {
        if (indice < 0 || indice >= playlists.size()) {
            JOptionPane.showMessageDialog(null,
                "Playlist inválida. Seleccione una playlist de la lista.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        this.indicePlaylistActual = indice;
        this.playlistActual = playlists.get(indice);
    }

    /**
     * Avanza a la siguiente canción de la playlist.
     * Valida que haya playlist seleccionada y que no sea la última canción.
     */
    public void siguienteCancion() {
        if (playlistActual == null) {
            JOptionPane.showMessageDialog(null,
                "Debe seleccionar una playlist primero.",
                "Sin playlist",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!playlistActual.siguiente()) {
            JOptionPane.showMessageDialog(null,
                "Esta es la última canción de la playlist.",
                "Última canción",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Retrocede a la canción anterior de la playlist.
     * Valida que haya playlist seleccionada y que no sea la primera canción.
     */
    public void cancionAnterior() {
        if (playlistActual == null) {
            JOptionPane.showMessageDialog(null,
                "Debe seleccionar una playlist primero.",
                "Sin playlist",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!playlistActual.anterior()) {
            JOptionPane.showMessageDialog(null,
                "Esta es la primera canción de la playlist.",
                "Primera canción",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Obtiene la canción actualmente seleccionada.
     *
     * @return Canción actual o null si no hay playlist seleccionada
     */
    public Cancion getCancionActual() {
        if (playlistActual == null) {
            return null;
        }
        return playlistActual.getCancionActual();
    }

    /**
     * Obtiene la lista de playlists disponibles.
     *
     * @return ArrayList con todas las playlists
     */
    public ArrayList<Playlist> getPlaylists() {
        return playlists;
    }

    /**
     * Obtiene la playlist actualmente seleccionada.
     *
     * @return Playlist actual o null si no hay selección
     */
    public Playlist getPlaylistActual() {
        return playlistActual;
    }

    /**
     * Verifica si hay una playlist seleccionada.
     *
     * @return true si hay playlist seleccionada, false en caso contrario
     */
    public boolean hayPlaylistSeleccionada() {
        return playlistActual != null;
    }

    /**
     * Verifica si la canción actual es la última de la playlist.
     *
     * @return true si es la última, false en caso contrario
     */
    public boolean esUltimaCancion() {
        if (playlistActual == null) {
            return false;
        }
        return playlistActual.getIndiceActual() == playlistActual.getTotalCanciones() - 1;
    }

    /**
     * Verifica si la canción actual es la primera de la playlist.
     *
     * @return true si es la primera, false en caso contrario
     */
    public boolean esPrimeraCancion() {
        if (playlistActual == null) {
            return false;
        }
        return playlistActual.getIndiceActual() == 0;
    }

    /**
     * Genera una cadena con el estado actual del modo reproducción.
     *
     * @return String con información de la canción y playlist actual
     */
    public String getInfoEstado() {
        StringBuilder info = new StringBuilder();
        info.append("══════════════════════════════════════\n");
        info.append("   MODO REPRODUCCIÓN\n");
        info.append("══════════════════════════════════════\n\n");

        if (playlistActual == null) {
            info.append("No hay playlist seleccionada.\n");
            info.append("\nPlaylists disponibles: ").append(playlists.size());
        } else {
            Cancion cancion = getCancionActual();
            info.append("Playlist: ").append(playlistActual.getNombre()).append("\n");
            info.append("Canción: ").append(playlistActual.getIndiceActual() + 1)
                .append("/").append(playlistActual.getTotalCanciones()).append("\n\n");

            if (cancion != null) {
                info.append("Título: ").append(cancion.getNombre()).append("\n");
                info.append("Artista: ").append(cancion.getArtista()).append("\n");
                info.append("Duración: ").append(cancion.getDuracion()).append("\n");
                info.append("Género: ").append(cancion.getGenero());
            }
        }

        return info.toString();
    }
}
