package Views;

import Model.ProbabilidadCondicional; // Modelo (Nombre asumido)
import Controller.probabilidadCondicionalController; // main.java.Controller (Nombre proporcionado)

import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

/**
 * Vista (View) para el cálculo de la Probabilidad Condicional P(A|B).
 * Implementa la interfaz gráfica y proporciona los getters necesarios al main.java.Controller.
 */
public class probabilidadCondicionalview extends JFrame { // << NOTA: Usando el nombre exacto con minúsculas

    // --- Componentes de la Interfaz ---
    private JTextField txtCasosAyB;         // n(A y B) -> Casos favorables a la intersección
    private JTextField txtCasosB;           // n(B) -> Casos de la condición (nuevo espacio muestral)
    private JTextField txtResultado;        // Muestra el resultado P(A|B)
    private JButton btnCalcular;
    private JButton btnSalir;

    private JPanel PanelPrincipal;

    // Formato para el resultado
    private static final DecimalFormat df = new DecimalFormat("0.000");

    // --- Constructor ---
    public probabilidadCondicionalview() {
        setTitle("Cálculo de Probabilidad Condicional P(A|B)");
        initializeComponents();
        setupLayout();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    // --- Inicialización de Componentes ---
    private void initializeComponents() {
        txtCasosAyB = new JTextField(10);
        txtCasosB = new JTextField(10);

        txtResultado = new JTextField(10);
        txtResultado.setEditable(false);
        txtResultado.setBackground(Color.LIGHT_GRAY);

        btnCalcular = new JButton("Calcular P(A|B)");
        btnSalir = new JButton("Salir");
    }

    // --- Configuración del Layout ---
    private void setupLayout() {
        PanelPrincipal = new JPanel(new BorderLayout(10, 10));
        PanelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Panel de Entradas
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Entradas para P(A|B)"));

        inputPanel.add(new JLabel("Casos n(A y B):"));
        inputPanel.add(txtCasosAyB);

        inputPanel.add(new JLabel("Casos n(B / condicion):"));
        inputPanel.add(txtCasosB);

        inputPanel.add(new JLabel("Resultado P(A|B):"));
        inputPanel.add(txtResultado);

        PanelPrincipal.add(inputPanel, BorderLayout.CENTER);

        // Panel de Botones
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.add(btnCalcular);
        buttonPanel.add(btnSalir);

        PanelPrincipal.add(buttonPanel, BorderLayout.SOUTH);

        this.setContentPane(PanelPrincipal);
    }

    // ---------------------------------------------
    // --- Getters Requeridos por el main.java.Controller ---
    // ---------------------------------------------

    /** Retorna el texto de los casos de la Intersección n(A y B). */
    public String getCasosAyBText() {
        return txtCasosAyB.getText();
    }

    /** Retorna el texto de los casos de la Condición n(B). */
    public String getCasosBText() {
        return txtCasosB.getText();
    }

    public JButton getBtnCalcular() {
        return btnCalcular;
    }

    public JButton getBtnSalir() {
        return btnSalir;
    }

    // ----------------------------------------------------
    // --- Métodos de Interacción del main.java.Controller a la Vista ---
    // ----------------------------------------------------

    /** Establece el resultado de la probabilidad en el campo de texto (en formato porcentaje). */
    public void setResultado(double probabilidad) {
        double porcentaje = probabilidad * 100;
        txtResultado.setText(df.format(porcentaje) + "%");
    }

    /** Muestra un mensaje de error al usuario. */
    public void mostrarMensajeError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error de Entrada", JOptionPane.ERROR_MESSAGE);
    }

    // --- Método Principal para lanzar la aplicación (DEMO) ---
    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            // Instanciando y conectando las clases con los nombres especificados
            ProbabilidadCondicional model = new ProbabilidadCondicional();
            probabilidadCondicionalview view = new probabilidadCondicionalview();
            new probabilidadCondicionalController(model, view); // Conecta la lógica

            view.setVisible(true);
        });
    }
}