package vista;

import interfaces.IRadioClaseA;
import enums.ModoOperacion;
import modelos.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Clase que representa la interfaz gráfica del radio Mercedes-Benz Clase A.
 * Utiliza Swing para crear una interfaz interactiva y reactiva.
 * Interactúa con el radio ÚNICAMENTE a través de la interface IRadioClaseA
 * para garantizar polimorfismo e intercambiabilidad de implementaciones.
 *
 * @author Weslly Cabrera
 * @version 1.0
 * @since 2024-11-21
 */
public class InterfazGrafica extends JFrame {
    /**
     * Referencia al radio a través de la interface (polimorfismo).
     */
    private IRadioClaseA radio;

    // ==================== COMPONENTES DISPLAY ====================
    /**
     * Área de texto para mostrar el estado del radio.
     */
    private JTextArea txtDisplay;

    // ==================== COMPONENTES NAVEGACIÓN ====================
    /**
     * Botón para cambiar al modo radio.
     */
    private JButton btnModoRadio;

    /**
     * Botón para cambiar al modo reproducción.
     */
    private JButton btnModoReproduccion;

    /**
     * Botón para cambiar al modo teléfono.
     */
    private JButton btnModoTelefono;

    /**
     * Botón para cambiar al modo productividad.
     */
    private JButton btnModoProductividad;

    // ==================== COMPONENTES CONTROLES GLOBALES ====================
    /**
     * Botón para encender/apagar el radio.
     */
    private JButton btnEncender;

    /**
     * Botón para subir volumen.
     */
    private JButton btnVolumenMas;

    /**
     * Botón para bajar volumen.
     */
    private JButton btnVolumenMenos;

    /**
     * Label para mostrar el volumen actual.
     */
    private JLabel lblVolumen;

    // ==================== COMPONENTES MODO RADIO ====================
    /**
     * Botón para cambiar banda FM/AM.
     */
    private JButton btnCambiarBanda;

    /**
     * Botón para subir frecuencia.
     */
    private JButton btnSubirFrecuencia;

    /**
     * Botón para bajar frecuencia.
     */
    private JButton btnBajarFrecuencia;

    /**
     * Botón para guardar emisora.
     */
    private JButton btnGuardarEmisora;

    /**
     * ComboBox para seleccionar emisoras guardadas.
     */
    private JComboBox<String> cmbEmisoras;

    /**
     * Botón para cargar emisora seleccionada.
     */
    private JButton btnCargarEmisora;

    // ==================== COMPONENTES MODO REPRODUCCIÓN ====================
    /**
     * ComboBox para seleccionar playlist.
     */
    private JComboBox<String> cmbPlaylists;

    /**
     * Botón para canción anterior.
     */
    private JButton btnCancionAnterior;

    /**
     * Botón para siguiente canción.
     */
    private JButton btnSiguienteCancion;

    // ==================== COMPONENTES MODO TELÉFONO ====================
    /**
     * Botón para conectar/desconectar teléfono.
     */
    private JButton btnConectarTelefono;

    /**
     * ComboBox para seleccionar contacto.
     */
    private JComboBox<String> cmbContactos;

    /**
     * Botón para realizar llamada.
     */
    private JButton btnLlamar;

    /**
     * Botón para finalizar llamada.
     */
    private JButton btnFinalizarLlamada;

    /**
     * Botón para cambiar modo de audio.
     */
    private JButton btnCambiarAudio;

    // ==================== COMPONENTES MODO PRODUCTIVIDAD ====================
    /**
     * Campo de texto para destino del viaje.
     */
    private JTextField txtDestino;

    /**
     * Spinner para seleccionar día del viaje.
     */
    private JSpinner spnDia;

    /**
     * Spinner para seleccionar mes del viaje.
     */
    private JSpinner spnMes;

    /**
     * Spinner para seleccionar año del viaje.
     */
    private JSpinner spnAnio;

    /**
     * Spinner para seleccionar hora del viaje.
     */
    private JSpinner spnHora;

    /**
     * Spinner para seleccionar minutos del viaje.
     */
    private JSpinner spnMinutos;

    /**
     * Área de texto para notas del viaje.
     */
    private JTextArea txtNotas;

    /**
     * Botón para planificar viaje.
     */
    private JButton btnPlanificarViaje;

    /**
     * ComboBox para mostrar viajes planificados.
     */
    private JComboBox<String> cmbViajes;

    /**
     * Botón para ver detalles de viaje.
     */
    private JButton btnVerDetalles;

    // ==================== PANEL DE CONTROLES CON CARDLAYOUT ====================
    /**
     * Panel que contiene los controles específicos de cada modo.
     */
    private JPanel panelControles;

    /**
     * Layout para cambiar entre paneles de controles.
     */
    private CardLayout cardLayout;

    /**
     * Constructor que inicializa la interfaz gráfica.
     * Recibe el radio a través de la interface IRadioClaseA (polimorfismo).
     *
     * @param radio Radio a controlar a través de la interface
     */
    public InterfazGrafica(IRadioClaseA radio) {
        this.radio = radio;
        inicializarComponentes();
        actualizarDisplay();
        actualizarEstadoControles();
    }

    /**
     * Inicializa todos los componentes de la interfaz gráfica.
     * Crea paneles, botones, listeners y configura el layout.
     */
    private void inicializarComponentes() {
        // Configuración del JFrame
        setTitle("Radio Mercedes-Benz Clase A");
        setSize(850, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));
        setLocationRelativeTo(null);

        // Panel principal con padding
        JPanel panelPrincipal = new JPanel(new BorderLayout(5, 5));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));

        // Panel superior que contiene display y navegación
        JPanel panelSuperior = new JPanel(new BorderLayout(5, 5));
        panelSuperior.add(crearPanelDisplay(), BorderLayout.NORTH);
        panelSuperior.add(crearPanelNavegacion(), BorderLayout.CENTER);

        // Crear panel de controles con scroll
        JPanel controles = crearPanelControles();
        JScrollPane scrollControles = new JScrollPane(controles);
        scrollControles.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollControles.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollControles.setBorder(null);
        scrollControles.getVerticalScrollBar().setUnitIncrement(16);

        // Crear paneles
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(scrollControles, BorderLayout.CENTER);

        add(panelPrincipal, BorderLayout.CENTER);
        add(crearPanelControlesGlobales(), BorderLayout.SOUTH);
    }

    /**
     * Crea el panel superior que muestra el estado del radio.
     *
     * @return Panel display
     */
    private JPanel crearPanelDisplay() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Display"));

        txtDisplay = new JTextArea(10, 50);
        txtDisplay.setEditable(false);
        txtDisplay.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtDisplay.setBackground(new Color(240, 240, 240));
        txtDisplay.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JScrollPane scrollPane = new JScrollPane(txtDisplay);
        scrollPane.setPreferredSize(new Dimension(750, 200));
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Crea el panel de navegación con botones para cambiar de modo.
     *
     * @return Panel de navegación
     */
    private JPanel crearPanelNavegacion() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Modos de Operación"));

        btnModoRadio = new JButton("RADIO");
        btnModoRadio.setPreferredSize(new Dimension(150, 40));

        btnModoReproduccion = new JButton("REPRODUCCIÓN");
        btnModoReproduccion.setPreferredSize(new Dimension(150, 40));

        btnModoTelefono = new JButton("TELÉFONO");
        btnModoTelefono.setPreferredSize(new Dimension(150, 40));

        btnModoProductividad = new JButton("PRODUCTIVIDAD");
        btnModoProductividad.setPreferredSize(new Dimension(150, 40));

        // Listeners
        btnModoRadio.addActionListener(e -> cambiarModo(ModoOperacion.RADIO));
        btnModoReproduccion.addActionListener(e -> cambiarModo(ModoOperacion.REPRODUCCION));
        btnModoTelefono.addActionListener(e -> cambiarModo(ModoOperacion.TELEFONO));
        btnModoProductividad.addActionListener(e -> cambiarModo(ModoOperacion.PRODUCTIVIDAD));

        panel.add(btnModoRadio);
        panel.add(btnModoReproduccion);
        panel.add(btnModoTelefono);
        panel.add(btnModoProductividad);

        return panel;
    }

    /**
     * Crea el panel de controles con CardLayout para cada modo.
     *
     * @return Panel de controles
     */
    private JPanel crearPanelControles() {
        cardLayout = new CardLayout();
        panelControles = new JPanel(cardLayout);
        panelControles.setBorder(BorderFactory.createTitledBorder("Controles"));

        panelControles.add(crearPanelVacio(), "MENU");
        panelControles.add(crearPanelRadio(), "RADIO");
        panelControles.add(crearPanelReproduccion(), "REPRODUCCION");
        panelControles.add(crearPanelTelefono(), "TELEFONO");
        panelControles.add(crearPanelProductividad(), "PRODUCTIVIDAD");

        return panelControles;
    }

    /**
     * Crea un panel vacío para el modo menú.
     *
     * @return Panel vacío
     */
    private JPanel crearPanelVacio() {
        JPanel panel = new JPanel();
        panel.add(new JLabel("Seleccione un modo de operación"));
        return panel;
    }

    /**
     * Crea el panel de controles del modo radio.
     *
     * @return Panel de controles de radio
     */
    private JPanel crearPanelRadio() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel superior para banda y frecuencia
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));

        btnCambiarBanda = new JButton("Cambiar Banda FM/AM");
        btnCambiarBanda.setPreferredSize(new Dimension(180, 35));

        btnBajarFrecuencia = new JButton("◄ -0.5");
        btnBajarFrecuencia.setPreferredSize(new Dimension(80, 35));

        btnSubirFrecuencia = new JButton("+0.5 ►");
        btnSubirFrecuencia.setPreferredSize(new Dimension(80, 35));

        panelSuperior.add(btnCambiarBanda);
        panelSuperior.add(btnBajarFrecuencia);
        panelSuperior.add(btnSubirFrecuencia);

        // Panel inferior para emisoras guardadas
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));

        btnGuardarEmisora = new JButton("Guardar Emisora Actual");
        btnGuardarEmisora.setPreferredSize(new Dimension(180, 35));

        JLabel lblEmisoras = new JLabel("Emisoras guardadas:");
        cmbEmisoras = new JComboBox<>();
        cmbEmisoras.setPreferredSize(new Dimension(250, 30));

        btnCargarEmisora = new JButton("Cargar");
        btnCargarEmisora.setPreferredSize(new Dimension(100, 35));

        panelInferior.add(btnGuardarEmisora);
        panelInferior.add(lblEmisoras);
        panelInferior.add(cmbEmisoras);
        panelInferior.add(btnCargarEmisora);

        // Listeners
        btnCambiarBanda.addActionListener(e -> {
            radio.cambiarBandaRadio();
            actualizarDisplay();
            actualizarListaEmisoras();
        });

        btnSubirFrecuencia.addActionListener(e -> {
            radio.subirFrecuencia();
            actualizarDisplay();
        });

        btnBajarFrecuencia.addActionListener(e -> {
            radio.bajarFrecuencia();
            actualizarDisplay();
        });

        btnGuardarEmisora.addActionListener(e -> {
            radio.guardarEmisora();
            actualizarDisplay();
            actualizarListaEmisoras();
        });

        btnCargarEmisora.addActionListener(e -> {
            if (cmbEmisoras.getSelectedIndex() >= 0 && radio instanceof modelos.Radio) {
                // Obtener la emisora seleccionada del combo
                modelos.Radio radioReal = (modelos.Radio) radio;
                Emisora emisoraSeleccionada = radioReal.getModoRadio().getEmisorasGuardadas()
                    .stream()
                    .filter(em -> em.getBanda() == radioReal.getModoRadio().getBanda())
                    .toArray(Emisora[]::new)[cmbEmisoras.getSelectedIndex()];

                // Encontrar la posición real en la lista completa
                int posicionReal = radioReal.getModoRadio().getEmisorasGuardadas().indexOf(emisoraSeleccionada) + 1;
                radio.cargarEmisora(posicionReal);
                actualizarDisplay();
            }
        });

        panel.add(panelSuperior, BorderLayout.NORTH);
        panel.add(panelInferior, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Crea el panel de controles del modo reproducción.
     *
     * @return Panel de controles de reproducción
     */
    private JPanel crearPanelReproduccion() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel superior para selección de playlist
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        JLabel lblPlaylist = new JLabel("Seleccionar Playlist:");
        cmbPlaylists = new JComboBox<>();
        cmbPlaylists.setPreferredSize(new Dimension(200, 30));
        JButton btnSeleccionarPlaylist = new JButton("Cargar");
        btnSeleccionarPlaylist.setPreferredSize(new Dimension(100, 35));

        panelSuperior.add(lblPlaylist);
        panelSuperior.add(cmbPlaylists);
        panelSuperior.add(btnSeleccionarPlaylist);

        // Panel inferior para navegación de canciones
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        btnCancionAnterior = new JButton("◄ Anterior");
        btnCancionAnterior.setPreferredSize(new Dimension(120, 40));
        btnSiguienteCancion = new JButton("Siguiente ►");
        btnSiguienteCancion.setPreferredSize(new Dimension(120, 40));

        panelInferior.add(btnCancionAnterior);
        panelInferior.add(btnSiguienteCancion);

        // Listeners
        btnSeleccionarPlaylist.addActionListener(e -> {
            int seleccion = cmbPlaylists.getSelectedIndex();
            if (seleccion >= 0) {
                radio.seleccionarPlaylist(seleccion);
                actualizarDisplay();
            }
        });

        btnCancionAnterior.addActionListener(e -> {
            radio.cancionAnterior();
            actualizarDisplay();
        });

        btnSiguienteCancion.addActionListener(e -> {
            radio.siguienteCancion();
            actualizarDisplay();
        });

        panel.add(panelSuperior, BorderLayout.NORTH);
        panel.add(panelInferior, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Crea el panel de controles del modo teléfono.
     *
     * @return Panel de controles de teléfono
     */
    private JPanel crearPanelTelefono() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel superior para conexión
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnConectarTelefono = new JButton("Conectar Teléfono");
        btnConectarTelefono.setPreferredSize(new Dimension(180, 35));
        panelSuperior.add(btnConectarTelefono);

        // Panel central para contactos y llamada
        JPanel panelCentral = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        JLabel lblContacto = new JLabel("Contacto:");
        cmbContactos = new JComboBox<>();
        cmbContactos.setPreferredSize(new Dimension(250, 30));
        btnLlamar = new JButton("Llamar");
        btnLlamar.setPreferredSize(new Dimension(100, 35));

        panelCentral.add(lblContacto);
        panelCentral.add(cmbContactos);
        panelCentral.add(btnLlamar);

        // Panel inferior para controles de llamada
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        btnFinalizarLlamada = new JButton("Finalizar Llamada");
        btnFinalizarLlamada.setPreferredSize(new Dimension(150, 35));
        btnCambiarAudio = new JButton("Cambiar Audio");
        btnCambiarAudio.setPreferredSize(new Dimension(150, 35));

        panelInferior.add(btnFinalizarLlamada);
        panelInferior.add(btnCambiarAudio);

        // Listeners
        btnConectarTelefono.addActionListener(e -> {
            if (radio instanceof modelos.Radio) {
                modelos.Radio radioReal = (modelos.Radio) radio;
                Telefono tel = radioReal.getModoTelefono().getTelefono();
                if (tel != null) {
                    if (radioReal.getModoTelefono().estaConectado()) {
                        radio.desconectarTelefono();
                        btnConectarTelefono.setText("Conectar Teléfono");
                    } else {
                        radio.conectarTelefono(tel);
                        btnConectarTelefono.setText("Desconectar Teléfono");
                        actualizarListaContactos();
                    }
                }
            }
            actualizarDisplay();
            actualizarEstadoControles();
        });

        btnLlamar.addActionListener(e -> {
            int seleccion = cmbContactos.getSelectedIndex();
            if (seleccion >= 0 && radio instanceof modelos.Radio) {
                modelos.Radio radioReal = (modelos.Radio) radio;
                Telefono tel = radioReal.getModoTelefono().getTelefono();
                if (tel != null && !tel.getContactos().isEmpty()) {
                    Contacto contacto = tel.getContactos().get(seleccion);
                    radio.llamarContacto(contacto);
                    actualizarDisplay();
                    actualizarEstadoControles();
                }
            }
        });

        btnFinalizarLlamada.addActionListener(e -> {
            radio.finalizarLlamada();
            actualizarDisplay();
            actualizarEstadoControles();
        });

        btnCambiarAudio.addActionListener(e -> {
            radio.cambiarModoAudio();
            actualizarDisplay();
        });

        panel.add(panelSuperior, BorderLayout.NORTH);
        panel.add(panelCentral, BorderLayout.CENTER);
        panel.add(panelInferior, BorderLayout.SOUTH);

        return panel;
    }

    /**
     * Crea el panel de controles del modo productividad.
     *
     * @return Panel de controles de productividad
     */
    private JPanel crearPanelProductividad() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        // Panel principal con grid compacto
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder("Planificar Nuevo Viaje"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(3, 5, 3, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Fila 1: Destino
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelForm.add(new JLabel("Destino:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 5;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtDestino = new JTextField(30);
        panelForm.add(txtDestino, gbc);

        // Fila 2: Fecha
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        panelForm.add(new JLabel("Fecha:"), gbc);

        gbc.gridx = 1;
        spnDia = new JSpinner(new SpinnerNumberModel(1, 1, 31, 1));
        spnDia.setPreferredSize(new Dimension(50, 25));
        panelForm.add(spnDia, gbc);

        gbc.gridx = 2;
        panelForm.add(new JLabel("/"), gbc);

        gbc.gridx = 3;
        spnMes = new JSpinner(new SpinnerNumberModel(1, 1, 12, 1));
        spnMes.setPreferredSize(new Dimension(50, 25));
        panelForm.add(spnMes, gbc);

        gbc.gridx = 4;
        panelForm.add(new JLabel("/"), gbc);

        gbc.gridx = 5;
        spnAnio = new JSpinner(new SpinnerNumberModel(2024, 2024, 2030, 1));
        spnAnio.setPreferredSize(new Dimension(70, 25));
        panelForm.add(spnAnio, gbc);

        // Fila 3: Hora
        gbc.gridx = 0;
        gbc.gridy = 2;
        panelForm.add(new JLabel("Hora:"), gbc);

        gbc.gridx = 1;
        spnHora = new JSpinner(new SpinnerNumberModel(8, 0, 23, 1));
        spnHora.setPreferredSize(new Dimension(50, 25));
        panelForm.add(spnHora, gbc);

        gbc.gridx = 2;
        panelForm.add(new JLabel(":"), gbc);

        gbc.gridx = 3;
        spnMinutos = new JSpinner(new SpinnerNumberModel(0, 0, 59, 1));
        spnMinutos.setPreferredSize(new Dimension(50, 25));
        panelForm.add(spnMinutos, gbc);

        gbc.gridx = 4;
        gbc.gridwidth = 2;
        panelForm.add(new JLabel("(24hrs)"), gbc);

        // Fila 4: Notas
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        panelForm.add(new JLabel("Notas:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 5;
        gbc.fill = GridBagConstraints.BOTH;
        txtNotas = new JTextArea(2, 30);
        txtNotas.setLineWrap(true);
        txtNotas.setWrapStyleWord(true);
        JScrollPane scrollNotas = new JScrollPane(txtNotas);
        scrollNotas.setPreferredSize(new Dimension(350, 40));
        panelForm.add(scrollNotas, gbc);

        // Fila 5: Botón planificar
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 6;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        btnPlanificarViaje = new JButton("Planificar Viaje");
        btnPlanificarViaje.setPreferredSize(new Dimension(150, 30));
        btnPlanificarViaje.addActionListener(e -> {
            // Construir fecha en formato DD/MM/AAAA
            String fecha = String.format("%02d/%02d/%04d",
                (Integer)spnDia.getValue(),
                (Integer)spnMes.getValue(),
                (Integer)spnAnio.getValue());

            // Construir hora en formato HH:MM
            String hora = String.format("%02d:%02d",
                (Integer)spnHora.getValue(),
                (Integer)spnMinutos.getValue());

            boolean exito = radio.planificarViaje(
                txtDestino.getText(),
                fecha,
                hora,
                txtNotas.getText()
            );

            if (exito) {
                // Limpiar campos
                txtDestino.setText("");
                spnDia.setValue(1);
                spnMes.setValue(1);
                spnAnio.setValue(2024);
                spnHora.setValue(8);
                spnMinutos.setValue(0);
                txtNotas.setText("");
                actualizarListaViajes();
            }
            actualizarDisplay();
        });
        panelForm.add(btnPlanificarViaje, gbc);

        // Panel de viajes planificados (más compacto)
        JPanel panelViajes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelViajes.setBorder(BorderFactory.createTitledBorder("Viajes Planificados"));

        JLabel lblViajes = new JLabel("Seleccionar viaje:");
        cmbViajes = new JComboBox<>();
        cmbViajes.setPreferredSize(new Dimension(300, 25));

        btnVerDetalles = new JButton("Ver Detalles");
        btnVerDetalles.setPreferredSize(new Dimension(120, 30));
        btnVerDetalles.addActionListener(e -> {
            int seleccion = cmbViajes.getSelectedIndex();
            if (seleccion >= 0 && radio instanceof modelos.Radio) {
                modelos.Radio radioReal = (modelos.Radio) radio;
                radioReal.getModoProductividad().seleccionarViaje(seleccion);
                actualizarDisplay();
            }
        });

        panelViajes.add(lblViajes);
        panelViajes.add(cmbViajes);
        panelViajes.add(btnVerDetalles);

        panel.add(panelForm, BorderLayout.NORTH);
        panel.add(panelViajes, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Crea el panel de controles globales (encender, volumen).
     *
     * @return Panel de controles globales
     */
    private JPanel crearPanelControlesGlobales() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Controles Globales"));

        btnEncender = new JButton("ENCENDER");
        btnEncender.setPreferredSize(new Dimension(150, 40));
        btnEncender.setBackground(new Color(100, 200, 100));
        btnEncender.addActionListener(e -> {
            if (radio.estaEncendido()) {
                radio.apagar();
                btnEncender.setText("ENCENDER");
                btnEncender.setBackground(new Color(100, 200, 100));
            } else {
                radio.encender();
                btnEncender.setText("APAGAR");
                btnEncender.setBackground(new Color(200, 100, 100));
                cardLayout.show(panelControles, "RADIO");
                cargarDatosIniciales();
            }
            actualizarDisplay();
            actualizarEstadoControles();
        });

        btnVolumenMenos = new JButton("VOL -");
        btnVolumenMas = new JButton("VOL +");
        lblVolumen = new JLabel("Volumen: 5");
        lblVolumen.setPreferredSize(new Dimension(100, 30));

        btnVolumenMenos.addActionListener(e -> {
            radio.bajarVolumen();
            lblVolumen.setText("Volumen: " + radio.getVolumen());
            actualizarDisplay();
        });

        btnVolumenMas.addActionListener(e -> {
            radio.subirVolumen();
            lblVolumen.setText("Volumen: " + radio.getVolumen());
            actualizarDisplay();
        });

        panel.add(btnEncender);
        panel.add(btnVolumenMenos);
        panel.add(lblVolumen);
        panel.add(btnVolumenMas);

        return panel;
    }

    /**
     * Cambia el modo de operación del radio y actualiza la vista.
     *
     * @param modo Modo de operación a activar
     */
    private void cambiarModo(ModoOperacion modo) {
        radio.cambiarModo(modo);
        cardLayout.show(panelControles, modo.toString());
        actualizarDisplay();
        actualizarEstadoControles();

        // Cargar datos específicos del modo
        if (modo == ModoOperacion.RADIO) {
            actualizarListaEmisoras();
        } else if (modo == ModoOperacion.REPRODUCCION) {
            actualizarListaPlaylists();
        } else if (modo == ModoOperacion.TELEFONO) {
            actualizarListaContactos();
        } else if (modo == ModoOperacion.PRODUCTIVIDAD) {
            actualizarListaViajes();
        }
    }

    /**
     * Actualiza el display con el estado completo del radio.
     */
    private void actualizarDisplay() {
        txtDisplay.setText(radio.getEstadoCompleto());
    }

    /**
     * Actualiza el estado de habilitación de los controles según el contexto.
     */
    private void actualizarEstadoControles() {
        boolean radioEncendido = radio.estaEncendido();
        boolean hayLlamada = radio.hayLlamadaActiva();

        // Controles de navegación
        btnModoRadio.setEnabled(radioEncendido && !hayLlamada);
        btnModoReproduccion.setEnabled(radioEncendido && !hayLlamada);
        btnModoTelefono.setEnabled(radioEncendido && !hayLlamada);
        btnModoProductividad.setEnabled(radioEncendido && !hayLlamada);

        // Botón de encender/apagar
        if (hayLlamada) {
            btnEncender.setEnabled(false);
        } else {
            btnEncender.setEnabled(true);
        }

        // Controles de volumen siempre habilitados si está encendido
        btnVolumenMas.setEnabled(radioEncendido);
        btnVolumenMenos.setEnabled(radioEncendido);
        lblVolumen.setText("Volumen: " + radio.getVolumen());

        // Actualizar texto del botón encender
        if (radioEncendido) {
            btnEncender.setText("APAGAR");
            btnEncender.setBackground(new Color(200, 100, 100));
        } else {
            btnEncender.setText("ENCENDER");
            btnEncender.setBackground(new Color(100, 200, 100));
        }
    }

    /**
     * Carga los datos iniciales al encender el radio.
     */
    private void cargarDatosIniciales() {
        actualizarListaEmisoras();
        actualizarListaPlaylists();
        actualizarListaContactos();
        actualizarListaViajes();
    }

    /**
     * Actualiza la lista de emisoras guardadas.
     * Filtra las emisoras para mostrar solo las de la banda actual.
     */
    private void actualizarListaEmisoras() {
        if (radio instanceof modelos.Radio) {
            modelos.Radio radioReal = (modelos.Radio) radio;
            cmbEmisoras.removeAllItems();

            // Filtrar solo emisoras de la banda actual
            enums.BandaRadio bandaActual = radioReal.getModoRadio().getBanda();
            for (Emisora emisora : radioReal.getModoRadio().getEmisorasGuardadas()) {
                if (emisora.getBanda() == bandaActual) {
                    cmbEmisoras.addItem(emisora.toString());
                }
            }
        }
    }

    /**
     * Actualiza la lista de playlists disponibles.
     */
    private void actualizarListaPlaylists() {
        if (radio instanceof modelos.Radio) {
            modelos.Radio radioReal = (modelos.Radio) radio;
            cmbPlaylists.removeAllItems();
            for (Playlist playlist : radioReal.getModoReproduccion().getPlaylists()) {
                cmbPlaylists.addItem(playlist.getNombre());
            }
        }
    }

    /**
     * Actualiza la lista de contactos del teléfono.
     */
    private void actualizarListaContactos() {
        if (radio instanceof modelos.Radio) {
            modelos.Radio radioReal = (modelos.Radio) radio;
            Telefono tel = radioReal.getModoTelefono().getTelefono();
            cmbContactos.removeAllItems();
            if (tel != null) {
                for (Contacto contacto : tel.getContactos()) {
                    cmbContactos.addItem(contacto.toString());
                }
            }
        }
    }

    /**
     * Actualiza la lista de viajes planificados.
     */
    private void actualizarListaViajes() {
        if (radio instanceof modelos.Radio) {
            modelos.Radio radioReal = (modelos.Radio) radio;
            cmbViajes.removeAllItems();
            for (Viaje viaje : radioReal.getModoProductividad().getViajesPlaneados()) {
                cmbViajes.addItem(viaje.toString());
            }
        }
    }
}
