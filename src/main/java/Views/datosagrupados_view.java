package Views;

import Controller.agrupacionDeDatosController;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Map;
import javax.swing.*;
import java.text.DecimalFormat;

public class datosagrupados_view extends JFrame {

    // --- Componentes de Entrada y Control ---
    private JTextField txtValores;
    private JTextField txtFrecuencias;
    private JButton btnCalcular;

    // --- Selectores de Modo de Cálculo ---
    private JRadioButton rbNoAgrupado;
    private JRadioButton rbAgrupado;
    private ButtonGroup grupoModo;

    // --- Campos de Información General y Tendencia Central ---
    private JTextField txtNTotal;      // Cantidad de Datos
    private JTextField txtMinima;      // Mínima
    private JTextField txtMaxima;      // Máxima
    private JTextField txtPromedio;    // Promedio (Media)

    // --- Campos de Dispersión ---
    private JTextField txtVarianza;
    private JTextField txtDesviacionEstandar;
    private JTextField txtRango;
    private JTextField txtCV;

    private JPanel panelPrincipal;

    private agrupacionDeDatosController controller;

    private static final DecimalFormat df = new DecimalFormat("0.000");

    public datosagrupados_view() {
        this.setTitle("Cálculo de Datos Agrupados y No Agrupados");
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Usar DISPOSE_ON_CLOSE para no cerrar el menú principal

        initializeComponents();
        setupLayout();

        this.setContentPane(panelPrincipal);

        this.controller = new agrupacionDeDatosController();
        this.btnCalcular.addActionListener(this::onCalcular);

        rbNoAgrupado.addActionListener(this::manejarSeleccionModo);
        rbAgrupado.addActionListener(this::manejarSeleccionModo);

        rbNoAgrupado.setSelected(true);
        manejarSeleccionModo(null); // Inicializa el estado del formulario

        this.pack();
        this.setLocationRelativeTo(null);
    }

    private void initializeComponents() {
        // Entradas
        txtValores = new JTextField(25);
        txtFrecuencias = new JTextField(25);
        btnCalcular = new JButton("Calcular Medidas");

        // Resultados
        txtNTotal = new JTextField(15);
        txtMinima = new JTextField(15);
        txtMaxima = new JTextField(15);
        txtPromedio = new JTextField(15);
        txtVarianza = new JTextField(15);
        txtDesviacionEstandar = new JTextField(15);
        txtRango = new JTextField(15);
        txtCV = new JTextField(15);

        // Deshabilitar edición
        JTextField[] results = {txtNTotal, txtMinima, txtMaxima, txtPromedio,
                txtVarianza, txtDesviacionEstandar, txtRango, txtCV};
        for (JTextField field : results) {
            field.setEditable(false);
            field.setBackground(Color.WHITE);
        }

        // Selectores de Modo
        rbNoAgrupado = new JRadioButton("Datos No Agrupados");
        rbAgrupado = new JRadioButton("Datos Agrupados");

        grupoModo = new ButtonGroup();
        grupoModo.add(rbNoAgrupado);
        grupoModo.add(rbAgrupado);
    }

    private void setupLayout() {
        panelPrincipal = new JPanel(new BorderLayout(15, 15));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // --- Panel de Modo (Norte) ---
        // Contenedor para la selección del tipo de datos (Agrupados / No Agrupados)
        JPanel modePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        modePanel.setBorder(BorderFactory.createTitledBorder("Tipo de Datos"));
        modePanel.add(rbNoAgrupado);
        modePanel.add(rbAgrupado);

        // --- Panel de Entrada (Centro Superior) ---
        // Contenedor para ingresar valores y frecuencias
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Valores de Entrada"));
        inputPanel.add(new JLabel("Valores (XI):"));
        inputPanel.add(txtValores);
        inputPanel.add(new JLabel("Frecuencias (FI):"));
        inputPanel.add(txtFrecuencias);

        // --- Panel de Resultados (Centro Inferior - 2 Columnas) ---
        // Se usa GridLayout para las 2 secciones de resultados: Información Básica y Dispersión
        // El número de columnas se reduce a 2.
        JPanel resultContainer = new JPanel(new GridLayout(1, 2, 20, 0));

        // Columna 1: Información Básica y Rango (4 filas)
        JPanel infoPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        infoPanel.setBorder(BorderFactory.createTitledBorder("Información Básica"));
        infoPanel.add(new JLabel("Cantidad de Datos (n):"));
        infoPanel.add(txtNTotal);
        infoPanel.add(new JLabel("Valor Mínimo:"));
        infoPanel.add(txtMinima);
        infoPanel.add(new JLabel("Valor Máximo:"));
        infoPanel.add(txtMaxima);
        infoPanel.add(new JLabel("Rango (Max - Min):"));
        infoPanel.add(txtRango);


        // Columna 2: Dispersión y Promedio (5 filas)
        // Se añade el Promedio a esta sección.
        JPanel dispersionPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        dispersionPanel.setBorder(BorderFactory.createTitledBorder("Medidas de Dispersión"));

        // El promedio se coloca primero en la lista de Dispersión
        dispersionPanel.add(new JLabel("Promedio/Media (μ):"));
        dispersionPanel.add(txtPromedio);

        dispersionPanel.add(new JLabel("Varianza (σ²):"));
        dispersionPanel.add(txtVarianza);
        dispersionPanel.add(new JLabel("Desviación Estándar (σ):"));
        dispersionPanel.add(txtDesviacionEstandar);
        dispersionPanel.add(new JLabel("Coeficiente de Variación (CV):"));
        dispersionPanel.add(txtCV);
        dispersionPanel.add(new JLabel("")); // Espaciador final para completar el layout
        dispersionPanel.add(new JLabel("")); // Espaciador final para completar el layout

        resultContainer.add(infoPanel);
        resultContainer.add(dispersionPanel);

        // --- Ensamblaje Final ---
        // Wrapper para organizar la entrada y los resultados en el centro
        JPanel centerWrapper = new JPanel(new BorderLayout(0, 15));
        centerWrapper.add(inputPanel, BorderLayout.NORTH);
        centerWrapper.add(resultContainer, BorderLayout.CENTER);

        // Añadir todos los paneles al panel principal
        panelPrincipal.add(modePanel, BorderLayout.NORTH);
        panelPrincipal.add(centerWrapper, BorderLayout.CENTER);
        panelPrincipal.add(btnCalcular, BorderLayout.PAGE_END);
    }

    /**
     * Habilita o deshabilita el campo de frecuencias dependiendo de la selección del radio button.
     * @param e Evento de acción (puede ser null durante la inicialización).
     */
    private void manejarSeleccionModo(ActionEvent e) {
        boolean isGrouped = rbAgrupado.isSelected();

        // Las frecuencias solo son editables si se seleccionan Datos Agrupados
        txtFrecuencias.setEditable(isGrouped);
        txtFrecuencias.setText(isGrouped ? txtFrecuencias.getText() : "");

        // Cambio de color de fondo para indicar si el campo está activo o inactivo
        txtFrecuencias.setBackground(isGrouped ? Color.WHITE : new Color(240, 240, 240));

        limpiarResultados();
        this.pack();
    }

    /**
     * Recoge los datos de entrada y llama al controlador para realizar los cálculos.
     * @param e Evento de acción del botón Calcular.
     */
    private void onCalcular(ActionEvent e) {
        String rawValores = this.txtValores.getText();
        String rawFrecuencias = this.txtFrecuencias.getText();

        boolean esAgrupado = rbAgrupado.isSelected();

        Map<String, Object> resultados = null;

        try {
            // Llama al método del controlador para procesar los datos
            resultados = this.controller.procesarCalculos(rawValores, rawFrecuencias, esAgrupado);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error inesperado en el cálculo: " + ex.getMessage(), "Error Fatal", JOptionPane.ERROR_MESSAGE);
            return;
        }

        limpiarResultados();

        if (resultados.containsKey("Error")) {
            JOptionPane.showMessageDialog(this, resultados.get("Error"), "Error de Entrada", JOptionPane.ERROR_MESSAGE);
        } else {
            // --- MOSTRAR INFORMACIÓN BÁSICA ---
            this.txtNTotal.setText(df.format((Double)resultados.get("N_Total")));
            this.txtMinima.setText(df.format((Double)resultados.get("Minima")));
            this.txtMaxima.setText(df.format((Double)resultados.get("Maxima")));

            // --- MOSTRAR DISPERSIÓN y PROMEDIO ---
            this.txtPromedio.setText(df.format((Double)resultados.get("Promedio")));
            this.txtRango.setText(df.format((Double)resultados.get("Rango")));
            this.txtVarianza.setText(df.format((Double)resultados.get("Varianza")));
            this.txtDesviacionEstandar.setText(df.format((Double)resultados.get("DesviacionEstandar")));
            this.txtCV.setText(df.format((Double)resultados.get("CV")) + "%");
        }
    }

    /**
     * Restablece todos los campos de resultados a cadenas vacías.
     */
    private void limpiarResultados() {
        this.txtNTotal.setText("");
        this.txtMinima.setText("");
        this.txtMaxima.setText("");
        this.txtPromedio.setText("");
        this.txtVarianza.setText("");
        this.txtDesviacionEstandar.setText("");
        this.txtRango.setText("");
        this.txtCV.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            datosagrupados_view view = new datosagrupados_view();
            view.setVisible(true);
        });
    }
}