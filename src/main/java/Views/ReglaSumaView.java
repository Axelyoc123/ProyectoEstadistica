package Views;

import Model.ReglaSumaModel;
import Controller.ReglaSumaController;

import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

/**
 * Vista para la Regla de la Suma de Probabilidad (P(A o B)).
 */
public class ReglaSumaView extends JFrame {

    private JPanel PanelPrincipal; // Asume que este panel contiene todos los componentes
    private JTextField txtFavorablesA;
    private JTextField txtFavorablesB;
    private JTextField txtInterseccion;
    private JTextField txtCasosTotales;
    private JTextField txtResultado;
    private JButton btnCalcular;
    private JButton btnSalir;

    private static final DecimalFormat df = new DecimalFormat("0.000");

    public ReglaSumaView() {
        super("Regla de la Suma de Probabilidad (P(A o B))");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(true);

        // --- INICIALIZACIÓN DE COMPONENTES SIMULADA ---
        // Puesto que tu código original asumía que PanelPrincipal y sus componentes
        // se definían en un diseñador, los inicializaremos aquí para que compile y funcione.
        initializeComponents();
        setupLayout(); // Define la estructura del PanelPrincipal
        // ----------------------------------------------

        this.setContentPane(PanelPrincipal);

        this.pack();
        this.setSize(400, 300); // Agrandar el formulario (como solicitaste)
        this.setLocationRelativeTo(null); // Centrar el formulario
    }

    // Método agregado para definir la estructura del JPanel (necesario para que 'pack()' y 'setSize()' funcionen)
    private void initializeComponents() {
        txtFavorablesA = new JTextField(10);
        txtFavorablesB = new JTextField(10);
        txtInterseccion = new JTextField(10);
        txtCasosTotales = new JTextField(10);
        txtResultado = new JTextField(10);
        txtResultado.setEditable(false);
        txtResultado.setBackground(Color.LIGHT_GRAY);
        btnCalcular = new JButton("Calcular P(A o B)");
        btnSalir = new JButton("Salir");
    }

    private void setupLayout() {
        PanelPrincipal = new JPanel(new BorderLayout(15, 15));
        PanelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Entradas de Casos"));

        inputPanel.add(new JLabel("Casos Favorables A:"));
        inputPanel.add(txtFavorablesA);
        inputPanel.add(new JLabel("Casos Favorables B:"));
        inputPanel.add(txtFavorablesB);
        inputPanel.add(new JLabel("Casos de la Intersección:"));
        inputPanel.add(txtInterseccion);
        inputPanel.add(new JLabel("Casos Totales:"));
        inputPanel.add(txtCasosTotales);

        inputPanel.add(new JLabel("Resultado P(A o B):")); // Etiqueta ajustada
        inputPanel.add(txtResultado);

        PanelPrincipal.add(inputPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.add(btnCalcular);
        buttonPanel.add(btnSalir);

        PanelPrincipal.add(buttonPanel, BorderLayout.SOUTH);
    }

    // =================================================================
    // MÉTODOS GETTERS
    // =================================================================

    public String getCasosFavorablesAText() { return txtFavorablesA.getText(); }
    public String getCasosFavorablesBText() { return txtFavorablesB.getText(); }
    public String getInterseccionText() { return txtInterseccion.getText(); }
    public String getCasosTotalesText() { return txtCasosTotales.getText(); }
    public JButton getBtnCalcular() { return btnCalcular; }
    public JButton getBtnSalir() { return btnSalir; }

    // =================================================================
    // MÉTODOS SETTERS (Ajustado para mostrar porcentaje)
    // =================================================================

    /**
     * Muestra el resultado de la probabilidad en el campo de texto en porcentaje.
     * @param probabilidad El valor de la probabilidad (0.0 a 1.0).
     */
    public void setResultado(double probabilidad) {
        double porcentaje = probabilidad * 100; // Multiplicar por 100
        txtResultado.setText(df.format(porcentaje) + "%");
    }

    public void mostrarMensajeError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error de Entrada", JOptionPane.ERROR_MESSAGE);
    }

    // =================================================================
    // MÉTODO MAIN
    // =================================================================

    public static void main(String[] args){
        // Asumiendo la existencia de main.java.Controller.ReglaSumaController
        SwingUtilities.invokeLater(() -> {
            ReglaSumaModel model = new ReglaSumaModel();
            ReglaSumaView view = new ReglaSumaView();
            new ReglaSumaController(model, view);

            view.setVisible(true);
        });
    }
}