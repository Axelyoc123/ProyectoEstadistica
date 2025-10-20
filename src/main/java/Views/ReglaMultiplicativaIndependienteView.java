package Views;

import Controller.ReglaMultiplicativaIndependienteController;
import Model.ReglaMultiplicativaIndependienteModel;

import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

/**
 * Vista para la Regla Multiplicativa de eventos INDEPENDIENTES.
 * Pide 4 valores: n(A), n(S_A), n(B), n(S_B).
 */
public class ReglaMultiplicativaIndependienteView extends JFrame {

    private JTextField txtFavorablesA;
    private JTextField txtTotalesA;
    private JTextField txtFavorablesB;
    private JTextField txtTotalesB;
    private JTextField txtResultado;
    private JButton btnCalcular;
    private JButton btnSalir;
    private JPanel PanelPrincipal;

    private static final DecimalFormat df = new DecimalFormat("0.000");

    public ReglaMultiplicativaIndependienteView() {
        setTitle("Regla Multiplicativa (Eventos Independientes)");
        initializeComponents();
        setupLayout();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private void initializeComponents() {
        txtFavorablesA = new JTextField(10);
        txtTotalesA = new JTextField(10);
        txtFavorablesB = new JTextField(10);
        txtTotalesB = new JTextField(10);

        txtResultado = new JTextField(10);
        txtResultado.setEditable(false);
        txtResultado.setBackground(Color.LIGHT_GRAY);

        btnCalcular = new JButton("Calcular P(A y B)");
        btnSalir = new JButton("Salir");
    }

    private void setupLayout() {
        PanelPrincipal = new JPanel(new BorderLayout(15, 15));
        PanelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Casos de Eventos A y B"));

        // Entradas para el Evento A
        inputPanel.add(new JLabel("Casos Favorables A:"));
        inputPanel.add(txtFavorablesA);
        inputPanel.add(new JLabel("Casos Totales A:"));
        inputPanel.add(txtTotalesA);

        // Separador visual
        inputPanel.add(new JLabel("--- Evento B ---"));
        inputPanel.add(new JLabel("----------------"));

        // Entradas para el Evento B
        inputPanel.add(new JLabel("Casos Favorables B:"));
        inputPanel.add(txtFavorablesB);
        inputPanel.add(new JLabel("Casos Totales B:"));
        inputPanel.add(txtTotalesB);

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

    // --- Getters requeridos por el main.java.Controller ---
    public String getFavorablesAText() { return txtFavorablesA.getText(); }
    public String getTotalesAText() { return txtTotalesA.getText(); }
    public String getFavorablesBText() { return txtFavorablesB.getText(); }
    public String getTotalesBText() { return txtTotalesB.getText(); }
    public JButton getBtnCalcular() { return btnCalcular; }
    public JButton getBtnSalir() { return btnSalir; }

    // --- Métodos de Interacción ---
    public void setResultado(double probabilidad) {
        double porcentaje = probabilidad * 100;
        txtResultado.setText(df.format(porcentaje) + "%");
    }

    public void mostrarMensajeError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error de Entrada", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            ReglaMultiplicativaIndependienteModel model = new ReglaMultiplicativaIndependienteModel();
            ReglaMultiplicativaIndependienteView view = new ReglaMultiplicativaIndependienteView();
            // Conexión del main.java.Controller
            new ReglaMultiplicativaIndependienteController(model, view);
            view.setVisible(true);
        });
    }
}