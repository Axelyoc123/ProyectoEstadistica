package Views;

import Model.ReglaMultiplicativaDependienteModel;
import Controller.ReglaMultiplicativaDependienteController;

import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

/**
 * Vista para la Regla Multiplicativa de Eventos DEPENDIENTES.
 * Pide 4 valores: n(A), n(S), n(B|A), n(S|A).
 */
public class ReglaMultiplicativaDependienteView extends JFrame {

    // --- Componentes de la Interfaz ---
    private JTextField txtFavorablesA;           // n(A)
    private JTextField txtTotalesIniciales;      // n(S)
    private JTextField txtFavorablesBDespuesA;   // n(B|A)
    private JTextField txtTotalesRestantes;      // n(S|A)
    private JTextField txtResultado;
    private JButton btnCalcular;
    private JButton btnSalir;
    private JPanel PanelPrincipal;

    // Formato para el resultado
    private static final DecimalFormat df = new DecimalFormat("0.000");

    // --- Constructor ---
    public ReglaMultiplicativaDependienteView() {
        setTitle("Regla Multiplicativa (Eventos Dependientes)");
        initializeComponents();
        setupLayout();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack(); // Ajusta el tamaño de la ventana
        setLocationRelativeTo(null); // Centra la ventana
    }

    // --- Inicialización y Layout (Sin cambios funcionales, ya estaba correcto) ---
    private void initializeComponents() {
        // Campos para la primera probabilidad P(A)
        txtFavorablesA = new JTextField(10);
        txtTotalesIniciales = new JTextField(10);

        // Campos para la probabilidad condicional P(B|A)
        txtFavorablesBDespuesA = new JTextField(10);
        txtTotalesRestantes = new JTextField(10);

        // Campo de resultado
        txtResultado = new JTextField(10);
        txtResultado.setEditable(false);
        txtResultado.setBackground(Color.LIGHT_GRAY);

        // Botones
        btnCalcular = new JButton("Calcular P(A y B)");
        btnSalir = new JButton("Salir");
    }

    private void setupLayout() {
        PanelPrincipal = new JPanel(new BorderLayout(15, 15));
        PanelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Casos de Eventos Dependientes P(A) * P(B|A)"));

        // Entradas para el Evento A: P(A)
        inputPanel.add(new JLabel("1. Favorables A:"));
        inputPanel.add(txtFavorablesA);
        inputPanel.add(new JLabel("1. Totales Iniciales:"));
        inputPanel.add(txtTotalesIniciales);

        // Separador para P(B|A)
        inputPanel.add(new JLabel("--- P(B|A) ---"));
        inputPanel.add(new JLabel("----------------"));

        // Entradas para el Evento B: P(B|A)
        inputPanel.add(new JLabel("2. Favorables B:"));
        inputPanel.add(txtFavorablesBDespuesA);
        inputPanel.add(new JLabel("2. Totales Restantes:"));
        inputPanel.add(txtTotalesRestantes);

        PanelPrincipal.add(inputPanel, BorderLayout.CENTER);

        // Resultado y Botones
        JPanel bottomPanel = new JPanel(new BorderLayout(0, 10));

        JPanel resultPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        resultPanel.add(new JLabel("P(A y B):"));
        resultPanel.add(txtResultado);
        bottomPanel.add(resultPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.add(btnCalcular);
        buttonPanel.add(btnSalir);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        PanelPrincipal.add(bottomPanel, BorderLayout.SOUTH);

        this.setContentPane(PanelPrincipal);
    }

    // ---------------------------------------------
    // --- Getters requeridos por el main.java.Controller ---
    // ---------------------------------------------
    public String getFavorablesAText() { return txtFavorablesA.getText(); }
    public String getTotalesInicialesText() { return txtTotalesIniciales.getText(); }
    public String getFavorablesBDespuesAText() { return txtFavorablesBDespuesA.getText(); }
    public String getTotalesRestantesText() { return txtTotalesRestantes.getText(); }
    public JButton getBtnCalcular() { return btnCalcular; }
    public JButton getBtnSalir() { return btnSalir; }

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
            // 1. Instanciar el Modelo
            ReglaMultiplicativaDependienteModel model = new ReglaMultiplicativaDependienteModel();

            // 2. Instanciar la Vista
            ReglaMultiplicativaDependienteView view = new ReglaMultiplicativaDependienteView();

            // 3. Conectar el main.java.Controller a la Vista y el Modelo
            new ReglaMultiplicativaDependienteController(model, view);

            // 4. Mostrar la aplicación
            view.setVisible(true);
        });
    }
}