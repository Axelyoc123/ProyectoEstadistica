package Views;

import Controller.medidasTendenciasCentralController;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Map;
import javax.swing.*;
import java.text.DecimalFormat;

/**
 * Vista para el cálculo de Medidas de Tendencia Central.
 * Crea y gestiona todos los componentes visuales (GUI) directamente en el código.
 */
public class medidas_tendencia_central_form extends JFrame {

    // Componentes de la Interfaz
    private JTextField txtValores;
    private JTextField txtMediaAritmetica;
    private JTextField txtMediaPonderada;
    private JTextField txtMediana;
    private JTextField txtModa;
    private JTextField txtMitadRango;
    private JButton btnCalcular;
    private JTextField txtPorcentajes;
    private JPanel panelPrincipal; // Panel contenedor principal

    private medidasTendenciasCentralController controller;

    // Formato para los resultados numéricos
    private static final DecimalFormat df = new DecimalFormat("0.00");

    public medidas_tendencia_central_form() {
        this.setTitle("Cálculo de Medidas de Tendencia Central");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initializeComponents(); // Crea los componentes (JTextFields, Buttons)
        setupLayout();          // Organiza los componentes en el panelPrincipal

        this.setContentPane(panelPrincipal);

        this.controller = new medidasTendenciasCentralController();
        this.btnCalcular.addActionListener(this::onCalcular);

        this.pack();
        this.setLocationRelativeTo(null); // Centra la ventana en la pantalla
    }

    /**
     * Inicializa todos los componentes individuales (campos de texto y botones).
     */
    private void initializeComponents() {
        txtValores = new JTextField(25);
        txtPorcentajes = new JTextField(25);

        // Campos de resultado
        txtMediaAritmetica = new JTextField(15);
        txtMediana = new JTextField(15);
        txtMitadRango = new JTextField(15);
        txtModa = new JTextField(15);
        txtMediaPonderada = new JTextField(15);

        // Habilitar la edición de los campos de resultado
        txtMediaAritmetica.setEditable(false);
        txtMediana.setEditable(false);
        txtMitadRango.setEditable(false);
        txtModa.setEditable(false);
        txtMediaPonderada.setEditable(false);

        txtMediaAritmetica.setBackground(Color.WHITE);
        txtMediana.setBackground(Color.WHITE);
        txtMitadRango.setBackground(Color.WHITE);
        txtModa.setBackground(Color.WHITE);
        txtMediaPonderada.setBackground(Color.WHITE);

        btnCalcular = new JButton("Calcular Medidas");
    }

    /**
     * Define la disposición visual de los componentes en la ventana.
     */
    private void setupLayout() {
        panelPrincipal = new JPanel(new BorderLayout(15, 15));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // --- Panel de Entrada (Norte) ---
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Datos de Entrada"));
        inputPanel.add(new JLabel("Valores (separados por coma/espacio):"));
        inputPanel.add(txtValores);
        inputPanel.add(new JLabel("Porcentajes (separados por coma/espacio):"));
        inputPanel.add(txtPorcentajes);

        // --- Panel de Resultados (Centro) ---
        JPanel resultPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        resultPanel.setBorder(BorderFactory.createTitledBorder("Resultados de Tendencia Central"));

        resultPanel.add(new JLabel("Media Aritmética (μ):"));
        resultPanel.add(txtMediaAritmetica);
        resultPanel.add(new JLabel("Mediana:"));
        resultPanel.add(txtMediana);
        resultPanel.add(new JLabel("Mitad del Rango (Midrange):"));
        resultPanel.add(txtMitadRango);
        resultPanel.add(new JLabel("Moda:"));
        resultPanel.add(txtModa);
        resultPanel.add(new JLabel("Media Ponderada:"));
        resultPanel.add(txtMediaPonderada);

        // --- Panel de Botones (Sur) ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(btnCalcular);

        // --- Ensamblaje Final ---
        panelPrincipal.add(inputPanel, BorderLayout.NORTH);
        panelPrincipal.add(resultPanel, BorderLayout.CENTER);
        panelPrincipal.add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * Maneja el evento de clic del botón "Calcular Medidas".
     */
    private void onCalcular(ActionEvent e) {
        String rawValores = this.txtValores.getText();
        String rawPorcentajes = this.txtPorcentajes.getText();

        Map<String, Object> resultados = this.controller.procesarCalculos(rawValores, rawPorcentajes);

        if (resultados.containsKey("Error")) {
            // Manejo de Error de entrada (ej: valores vacíos)
            JOptionPane.showMessageDialog(this, resultados.get("Error"), "Error de Entrada", JOptionPane.ERROR_MESSAGE);
            limpiarResultados();
        } else {
            // Mostrar resultados

            // Usamos String.format para el formateo, ya que es más flexible.
            this.txtMediaAritmetica.setText(df.format((Double)resultados.get("Media Aritmetica")));
            this.txtMediana.setText(df.format((Double)resultados.get("Mediana")));
            this.txtMitadRango.setText(df.format((Double)resultados.get("Mitad del rango")));

            // La Moda ya viene como String formateado desde el Modelo
            this.txtModa.setText((String)resultados.get("Moda"));

            // Manejo especial para Media Ponderada: si es 0.0, asumimos que no se pudo calcular
            Double mediaPonderada = (Double)resultados.get("Media Ponderada");
            if (mediaPonderada.doubleValue() == 0.0 && !rawPorcentajes.trim().isEmpty()) {
                this.txtMediaPonderada.setText("N/A (Error en % o falta de datos)");
            } else if (mediaPonderada.doubleValue() == 0.0) {
                this.txtMediaPonderada.setText("--"); // No se proporcionaron porcentajes
            } else {
                this.txtMediaPonderada.setText(df.format(mediaPonderada));
            }
        }
    }

    /** Limpia todos los campos de resultados. */
    private void limpiarResultados() {
        this.txtMediaAritmetica.setText("");
        this.txtMediana.setText("");
        this.txtMitadRango.setText("");
        this.txtModa.setText("");
        this.txtMediaPonderada.setText("");
    }

    /**
     * Punto de entrada de la aplicación.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Creamos la instancia de la Vista que ya es el JFrame
            medidas_tendencia_central_form view = new medidas_tendencia_central_form();
            view.setVisible(true);
        });
    }
}