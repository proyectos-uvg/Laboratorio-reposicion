import interfaces.IRadioClaseA;
import modelos.Radio;
import vista.InterfazGrafica;

import javax.swing.SwingUtilities;

/**
 * Clase principal que inicia la aplicación del radio Mercedes-Benz Clase A.
 * Demuestra el uso de polimorfismo al pasar el Radio a través de la interface IRadioClaseA.
 *
 * Para intercambiar implementaciones, solo es necesario cambiar la línea:
 * Radio radio = new Radio();
 * por otra implementación de IRadioClaseA.
 *
 * @author Weslly Cabrera
 * @version 1.0
 * @since 2024-11-21
 */
public class Main {
    /**
     * Método principal que inicia la aplicación.
     * Crea la instancia del radio y la interfaz gráfica en el Event Dispatch Thread.
     *
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        // Ejecutar en el Event Dispatch Thread para garantizar thread-safety de Swing
        SwingUtilities.invokeLater(() -> {
            // ESTA ES LA ÚNICA LÍNEA QUE CAMBIARÍA PARA INTERCAMBIAR IMPLEMENTACIONES
            Radio radio = new Radio();

            // La interfaz gráfica recibe el radio a través de la interface (polimorfismo)
            InterfazGrafica gui = new InterfazGrafica(radio);
            gui.setVisible(true);
        });
    }
}
