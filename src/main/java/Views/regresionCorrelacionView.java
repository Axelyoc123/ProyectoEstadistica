package Views;

import Controller.regresionCorrelacionController;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.util.Map;
import javax.swing.*;
import javax.swing.JFileChooser;
import java.text.DecimalFormat;

/**
 * Vista de la Interfaz Gráfica para el cálculo de Regresión y Correlación Lineal Simple.
 */
public class regresionCorrelacionView extends JFrame {

    // --- Componentes de Interfaz ---
    private JTextField txtX;
    private JTextField txtY;
    private JButton btnCalcular;
    private JButton btnGenerarExcel;

    // --- Resultados de Correlación/Regresión ---
    private JTextField txtCovarianza;
    private JTextField txtDSX;
    private JTextField txtDSY;
    private JTextField txtCoefCorrelacion;
    private JTextField txtCoefDeterminacion;
    private JTextField txtRectaYsobreX;
    private JTextField txtRectaXsobreY;
    private JLabel lblRelacion; // ⬅️ REFERENCIA DIRECTA para evitar getComponent()

    // --- Componentes de Predicción ---
    private JTextField txtValorXPrediccion; // Valor de X que el usuario ingresa
    private JTextField txtValorYPrediccion; // Valor de Y que el usuario ingresa
    private JTextField txtResultadoYPredicho; // Resultado de Y'
    private JTextField txtResultadoXPredicho; // Resultado de X'
    private JButton btnPredecir; // Botón de predicción

    private JPanel panelPrincipal;

    private regresionCorrelacionController controller;
    private Map<String, Object> ultimosResultados = null;

    private static final DecimalFormat df = new DecimalFormat("0.000");

    public regresionCorrelacionView() {
        this.setTitle("Regresión y Correlación Lineal Simple");
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Usar DISPOSE para no cerrar el menú principal

        initializeComponents();
        setupLayout();

        this.setContentPane(panelPrincipal);

        this.controller = new regresionCorrelacionController();

        // Enlazar eventos
        this.btnCalcular.addActionListener(this::onCalcular);
        this.btnGenerarExcel.addActionListener(this::onGenerarExcel);
        this.btnPredecir.addActionListener(this::onPredecir); // Enlace de predicción

        this.pack();
        this.setLocationRelativeTo(null);
    }

    private void initializeComponents() {
        // Inicialización de campos de entrada y botones
        txtX = new JTextField(25);
        txtY = new JTextField(25);
        btnCalcular = new JButton("Calcular Regresión y Correlación");
        btnGenerarExcel = new JButton("Generar Gráfico en Excel (.xlsx)");
        btnGenerarExcel.setEnabled(false);

        // Inicialización de campos de resultado
        txtCovarianza = new JTextField(15);
        txtDSX = new JTextField(15);
        txtDSY = new JTextField(15);
        txtCoefCorrelacion = new JTextField(15);
        txtCoefDeterminacion = new JTextField(15);
        txtRectaYsobreX = new JTextField(30);
        txtRectaXsobreY = new JTextField(30);

        // Inicialización de componentes de Predicción
        txtValorXPrediccion = new JTextField(10);
        txtValorYPrediccion = new JTextField(10);
        txtResultadoYPredicho = new JTextField(10);
        txtResultadoXPredicho = new JTextField(10);
        btnPredecir = new JButton("Calcular valores");
        btnPredecir.setEnabled(false);

        // Deshabilitar edición de campos de resultado
        JTextField[] results = {txtCovarianza, txtDSX, txtDSY, txtCoefCorrelacion,
                txtCoefDeterminacion, txtRectaYsobreX, txtRectaXsobreY,
                txtResultadoYPredicho, txtResultadoXPredicho};
        for (JTextField field : results) {
            field.setEditable(false);
            field.setBackground(Color.WHITE);
        }
    }

    private void setupLayout() {
        panelPrincipal = new JPanel(new BorderLayout(15, 15));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Panel de Entrada de Datos (Norte)
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Valores de Variables (Separados por espacios o comas)"));
        inputPanel.add(new JLabel("Valores de X:"));
        inputPanel.add(txtX);
        inputPanel.add(new JLabel("Valores de Y:"));
        inputPanel.add(txtY);

        // --- Panel de Resultados (Centro Superior) ---
        JPanel resultContainer = new JPanel(new GridLayout(2, 1, 15, 15));

        // Sección de Correlación y Dispersión
        JPanel correlacionPanel = new JPanel(new GridLayout(3, 4, 10, 10));
        correlacionPanel.setBorder(BorderFactory.createTitledBorder("Medidas de Asociación y Dispersión"));

        correlacionPanel.add(new JLabel("Covarianza XY:"));
        correlacionPanel.add(txtCovarianza);
        correlacionPanel.add(new JLabel("Coef. Correlación:"));
        correlacionPanel.add(txtCoefCorrelacion);

        correlacionPanel.add(new JLabel("Desviación Estándar X:"));
        correlacionPanel.add(txtDSX);
        correlacionPanel.add(new JLabel("Coef. Determinación (r²):"));
        correlacionPanel.add(txtCoefDeterminacion);

        correlacionPanel.add(new JLabel("Desviación Estándar Y:"));
        correlacionPanel.add(txtDSY);
        correlacionPanel.add(new JLabel("Relación:"));
        lblRelacion = new JLabel("");
        correlacionPanel.add(lblRelacion);

        // Sección de Regresión
        JPanel regresionPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        regresionPanel.setBorder(BorderFactory.createTitledBorder("Rectas de Ajuste por Mínimos Cuadrados"));
        regresionPanel.add(new JLabel("Recta de Regresión Y sobre X (Y = a + bX):"));
        regresionPanel.add(txtRectaYsobreX);
        regresionPanel.add(new JLabel("Recta de Regresión X sobre Y (X = a + bY):"));
        regresionPanel.add(txtRectaXsobreY);

        resultContainer.add(correlacionPanel);
        resultContainer.add(regresionPanel);

        // --- Nueva Sección de Predicción (Centro Inferior) ---
        JPanel prediccionPanel = new JPanel(new GridLayout(3, 3, 10, 10));
        prediccionPanel.setBorder(BorderFactory.createTitledBorder("Calcular (Y = a + bX | X = a + bY)"));

        // Fila 1: Predicción Y sobre X
        prediccionPanel.add(new JLabel("Ingresar Valor X (para calcular Y):"));
        prediccionPanel.add(txtValorXPrediccion);
        prediccionPanel.add(new JLabel("Resultado de Y:"));
        prediccionPanel.add(txtResultadoYPredicho);

        // Fila 2: Predicción X sobre Y
        prediccionPanel.add(new JLabel("Ingresar Valor Y (para calcular X):"));
        prediccionPanel.add(txtValorYPrediccion);
        prediccionPanel.add(new JLabel("Resultado de X:"));
        prediccionPanel.add(txtResultadoXPredicho);

        // Fila 3: Botón
        prediccionPanel.add(new JLabel(""));
        prediccionPanel.add(btnPredecir);
        prediccionPanel.add(new JLabel(""));

        // --- Ensamblaje Final ---
        JPanel centerWrapper = new JPanel(new BorderLayout(0, 15));
        centerWrapper.add(resultContainer, BorderLayout.NORTH);
        centerWrapper.add(prediccionPanel, BorderLayout.CENTER);

        // Panel de Botones (Page End)
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        buttonPanel.add(btnCalcular);
        buttonPanel.add(btnGenerarExcel);

        panelPrincipal.add(inputPanel, BorderLayout.NORTH);
        panelPrincipal.add(centerWrapper, BorderLayout.CENTER);
        panelPrincipal.add(buttonPanel, BorderLayout.PAGE_END);
    }

    private String interpretarCorrelacion(double r) {
        double absR = Math.abs(r);
        if (absR >= 0.9) return "Muy Fuerte";
        if (absR >= 0.7) return "Fuerte";
        if (absR >= 0.5) return "Moderada";
        if (absR >= 0.3) return "Débil";
        if (absR > 0) return "Muy Débil";
        return "Nula o Inexistente";
    }

    /**
     * Maneja el evento de click en el botón Calcular.
     */
    private void onCalcular(ActionEvent e) {
        String rawX = this.txtX.getText();
        String rawY = this.txtY.getText();

        Map<String, Object> resultados = null;
        btnGenerarExcel.setEnabled(false);
        btnPredecir.setEnabled(false);
        limpiarResultados();
        limpiarPredicciones();

        try {
            resultados = this.controller.procesarRegresionCorrelacion(rawX, rawY);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error inesperado en el cálculo: " + ex.getMessage(), "Error Fatal", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (resultados.containsKey("Error")) {
            JOptionPane.showMessageDialog(this, resultados.get("Error"), "Error de Entrada", JOptionPane.ERROR_MESSAGE);
        } else {
            // Guardar resultados y habilitar Excel y Predicción
            this.ultimosResultados = resultados;
            btnGenerarExcel.setEnabled(true);
            btnPredecir.setEnabled(true);

            double r = (Double)resultados.get("RelacionCorrelacion");

            // Mostrar resultados en la interfaz
            this.txtCovarianza.setText(df.format((Double)resultados.get("CovarianzaXY")));
            this.txtDSX.setText(df.format((Double)resultados.get("DesviacionEstandarX")));
            this.txtDSY.setText(df.format((Double)resultados.get("DesviacionEstandarY")));

            this.txtCoefCorrelacion.setText(df.format(r));
            this.txtCoefDeterminacion.setText(df.format((Double)resultados.get("CoeficienteDeterminacion")));
            lblRelacion.setText(interpretarCorrelacion(r));

            // Asignación de Rectas (Ahora funcionará con Model corregido)
            this.txtRectaYsobreX.setText((String)resultados.get("Recta_Y_sobre_X"));
            this.txtRectaXsobreY.setText((String)resultados.get("Recta_X_sobre_Y"));
        }
    }

    /**
     * Maneja el evento de click en el botón Generar Excel. (Se mantiene intacto)
     */
    private void onGenerarExcel(ActionEvent e) {
        if (ultimosResultados == null || ultimosResultados.containsKey("Error")) {
            JOptionPane.showMessageDialog(this, "Debe calcular los datos primero.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Generar gráfico (.xlsx)");
        fileChooser.setSelectedFile(new File("Diagrama_Dispersión.xlsx"));

        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            String rutaArchivo = fileChooser.getSelectedFile().getAbsolutePath();

            String mensaje = controller.generarArchivoExcel(ultimosResultados, rutaArchivo);

            if (mensaje.startsWith("Error")) {
                JOptionPane.showMessageDialog(this, mensaje, "Error al Guardar", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, mensaje, "Excel Generado", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    /**
     * Maneja el evento de click en el botón Predecir.
     */
    private void onPredecir(ActionEvent e) {
        if (ultimosResultados == null || ultimosResultados.containsKey("Error")) {
            JOptionPane.showMessageDialog(this, "Debe calcular la regresión primero.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            // Obtener coeficientes del mapa de resultados
            double aYX = (Double) ultimosResultados.get("aYX");
            double bYX = (Double) ultimosResultados.get("bYX");
            double aXY = (Double) ultimosResultados.get("aXY");
            double bXY = (Double) ultimosResultados.get("bXY");

            // --- 1. Predicción Y sobre X (Y = a + bX) ---
            String xValueStr = txtValorXPrediccion.getText().trim();
            if (!xValueStr.isEmpty()) {
                double xValue = Double.parseDouble(xValueStr);
                double yPredicho = aYX + bYX * xValue;
                txtResultadoYPredicho.setText(df.format(yPredicho));
            } else {
                txtResultadoYPredicho.setText("");
            }

            // --- 2. Predicción X sobre Y (X = a + bY) ---
            String yValueStr = txtValorYPrediccion.getText().trim();
            if (!yValueStr.isEmpty()) {
                double yValue = Double.parseDouble(yValueStr);
                double xPredicho = aXY + bXY * yValue;
                txtResultadoXPredicho.setText(df.format(xPredicho));
            } else {
                txtResultadoXPredicho.setText("");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese solo números válidos para la predicción.", "Error de Entrada", JOptionPane.ERROR_MESSAGE);
            txtResultadoYPredicho.setText("");
            txtResultadoXPredicho.setText("");
        }
    }


    private void limpiarResultados() {
        this.txtCovarianza.setText("");
        this.txtDSX.setText("");
        this.txtDSY.setText("");
        this.txtCoefCorrelacion.setText("");
        this.txtCoefDeterminacion.setText("");
        this.txtRectaYsobreX.setText("");
        this.txtRectaXsobreY.setText("");
        limpiarPredicciones();
        if (lblRelacion != null) {
            lblRelacion.setText("");
        }
    }

    private void limpiarPredicciones() {
        this.txtValorXPrediccion.setText("");
        this.txtValorYPrediccion.setText("");
        this.txtResultadoYPredicho.setText("");
        this.txtResultadoXPredicho.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            regresionCorrelacionView view = new regresionCorrelacionView();
            view.setVisible(true);
        });
    }
}