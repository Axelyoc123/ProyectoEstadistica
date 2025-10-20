package Views;

import Controller.probabilidadSimpleController;
import Model.probabilidadSimpleModel;

import javax.swing.*;
import java.awt.*; // Necesario para componentes visuales
import java.text.DecimalFormat;

public class ProbabilidadSimpleView extends JFrame {

    private JTextField txtFavorables;
    private JTextField txtCasosTotales;
    private JTextField txtResultado;
    private JButton btnCalcular;
    private JButton btnSalir; // SU BOTÓN DE SALIR

    private JPanel PanelPrincipal; // Se inicializa en el constructor

    private static final DecimalFormat df = new DecimalFormat("0.000");

    public ProbabilidadSimpleView() {
        // Inicializar componentes (requerido para que PanelPrincipal NO sea null)
        initializeComponents();

        // 1. Configuración del JFrame (usando la instancia actual 'this')
        this.setTitle("Probabilidad Simple");
        // CRUCIAL: DISPOSE_ON_CLOSE para que el main_view reaparezca
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // 2. Establecer el contenido. PanelPrincipal ya está inicializado.
        this.setContentPane(PanelPrincipal);

        // 3. Empaquetar, Centrar y CONECTAR el Controller (lo más importante para su arquitectura)
        this.pack();
        this.setLocationRelativeTo(null); // Centrado

        // 4. Conectar Controller (MOVIDO del main)
        probabilidadSimpleModel model = new probabilidadSimpleModel();
        probabilidadSimpleController controller = new probabilidadSimpleController(model, this);
    }

    private void initializeComponents() {
        // Inicializar todos los componentes para que NO sean null
        txtFavorables = new JTextField(10);
        txtCasosTotales = new JTextField(10);
        txtResultado = new JTextField(10);
        txtResultado.setEditable(false);
        btnCalcular = new JButton("Calcular");
        btnSalir = new JButton("Salir"); // Usando su nombre original

        // Ensamblar el diseño en PanelPrincipal
        PanelPrincipal = new JPanel(new GridLayout(4, 2, 10, 10));
        PanelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        PanelPrincipal.add(new JLabel("Casos Favorables:"));
        PanelPrincipal.add(txtFavorables);
        PanelPrincipal.add(new JLabel("Casos Totales:"));
        PanelPrincipal.add(txtCasosTotales);
        PanelPrincipal.add(new JLabel("Probabilidad (%):"));
        PanelPrincipal.add(txtResultado);
        PanelPrincipal.add(btnCalcular);
        PanelPrincipal.add(btnSalir);
    }

    // --- Getters y Setters (Se mantienen sin cambios) ---
    public String getCasosFavorablesText() {
        return txtFavorables.getText();
    }
    public String getCasosTotalesText() {
        return txtCasosTotales.getText();
    }
    public JButton getBtnCalcular() {
        return btnCalcular;
    }
    public JButton getBtnSalir() { // SU BOTÓN MANTENIDO
        return btnSalir;
    }
    public void setResultado(double probabilidad) {
        double porcentaje = probabilidad * 100;
        txtResultado.setText(df.format(porcentaje) + "%");
    }
    public void mostrarMensajeError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error de Entrada", JOptionPane.ERROR_MESSAGE);
    }

    // Al mover la inicialización al constructor, el main se simplifica.
    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            ProbabilidadSimpleView view = new ProbabilidadSimpleView();
            view.setVisible(true);
            // El Controller ya se inicializó dentro del constructor
        });
    }
}