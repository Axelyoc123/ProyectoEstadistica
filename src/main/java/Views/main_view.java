package Views;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashMap;
import java.util.Map;

public class main_view extends JFrame {

    private final Map<String, JButton> botones = new HashMap<>();

    public main_view() {
        this.setTitle("Menú Principal de Análisis Estadístico");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout(15, 15));

        // --- Título ---
        JLabel lblTitulo = new JLabel("Seleccione una opción", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));

        // --- Panel de Módulos (Organización Lógica) ---
        JPanel panelModulos = new JPanel();
        panelModulos.setLayout(new GridLayout(3, 1, 20, 20)); // 3 Grupos principales
        panelModulos.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // 1. Módulo de Regresión y Correlación
        panelModulos.add(crearSeccion("1. Regresión y correlación Lineal", crearBoton("RegresionCorrelacion", "Regresión y Correlación Lineal")));

        // 2. Módulo de Datos Agrupados
        panelModulos.add(crearSeccion("2. Datos Agrupados / no agrupados y Medidas de tendencia Central",
                crearBoton("DatosAgrupados", "Datos Agrupados y No agrupados"),
                crearBoton("MedidasTendencia", "Medidas de Tendencia Central")
        ));

        // 3. Módulo de Probabilidad
        panelModulos.add(crearSeccion("3. Probabilidades",
                crearBoton("ProbabilidadSimple", "Probabilidad Simple"),
                crearBoton("ProbabilidadCondicional", "Probabilidad Condicional"),
                crearBoton("ReglaSuma", "Regla de la Suma"),
                crearBoton("ReglaMultiplicativaIndependiente", "Regla Multiplicativa (Independiente)"),
                crearBoton("ReglaMultiplicativaDependiente", "Regla Multiplicativa (Dependiente)")
        ));

        // --- Ensamblar Ventana ---
        this.add(lblTitulo, BorderLayout.NORTH);
        this.add(panelModulos, BorderLayout.CENTER);

        this.pack();
        this.setSize(750, 550); // Tamaño fijo para acomodar los botones
        this.setLocationRelativeTo(null);

        // Asignar manejador de eventos común
        botones.values().forEach(btn -> btn.addActionListener(this::manejarAccionBoton));
    }

    /**
     * Crea un JComponent que agrupa botones bajo un título de sección.
     */
    private JComponent crearSeccion(String titulo, JButton... botonesSeccion) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder(titulo));

        JPanel panelBotones = new JPanel(new GridLayout(1, botonesSeccion.length, 10, 10));

        for (JButton btn : botonesSeccion) {
            panelBotones.add(btn);
        }
        panel.add(panelBotones, BorderLayout.CENTER);
        return panel;
    }

    /**
     * Crea un botón y lo almacena en el mapa de botones.
     */
    private JButton crearBoton(String comando, String texto) {
        JButton btn = new JButton(texto);
        btn.setActionCommand(comando);
        botones.put(comando, btn);
        return btn;
    }

    /**
     * Manejador central que decide qué vista abrir basado en el ActionCommand.
     */
    private void manejarAccionBoton(ActionEvent e) {
        String comando = e.getActionCommand();
        JFrame vistaAbrir = null;

        switch (comando) {
            case "RegresionCorrelacion":
                vistaAbrir = new regresionCorrelacionView();
                break;
            case "DatosAgrupados":
                vistaAbrir = new datosagrupados_view();
                break;
            case "MedidasTendencia":
                 vistaAbrir = new medidas_tendencia_central_form();
                break;
            case "ProbabilidadSimple":
                 vistaAbrir = new ProbabilidadSimpleView();
                break;
            case "ProbabilidadCondicional":
                 vistaAbrir = new probabilidadCondicionalview();
                break;
            case "ReglaSuma":
                 vistaAbrir = new ReglaSumaView();
                break;
            case "ReglaMultiplicativaIndependiente":
                 vistaAbrir = new ReglaMultiplicativaIndependienteView();
                break;
            case "ReglaMultiplicativaDependiente":
                 vistaAbrir = new ReglaMultiplicativaDependienteView();
                break;
            default:
                JOptionPane.showMessageDialog(this, "Comando no reconocido.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
        }

        // Si se seleccionó una vista implementada (como RegresionCorrelacion)
        if (vistaAbrir != null) {
            abrirVista(vistaAbrir);
        }
    }

    private void abrirVista(JFrame vistaAbrir) {
        this.setVisible(false);
        vistaAbrir.setVisible(true);

        // Al cerrar la vista secundaria, regresar al menú principal
        vistaAbrir.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        vistaAbrir.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent windowEvent) {
                main_view.this.setVisible(true);
            }
        });
    }

    public static void main(String[] args) {
        // Ejecutar la interfaz en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> {
            main_view view = new main_view();
            view.setVisible(true);
        });
    }
}