package Controller;
import Model.ProbabilidadCondicional;
import Views.probabilidadCondicionalview;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// 1. CAMBIO CLAVE: La clase debe IMPLEMENTAR ActionListener
public class probabilidadCondicionalController implements ActionListener {

    private ProbabilidadCondicional model;
    private probabilidadCondicionalview view;

    public probabilidadCondicionalController(ProbabilidadCondicional model, probabilidadCondicionalview view) {
        this.model = model;
        this.view = view;

        // Conectar los botones de la Vista con el Controlador.
        // El 'this' se refiere a esta instancia del main.java.Controller, que ahora es un ActionListener
        this.view.getBtnCalcular().addActionListener(this);
        this.view.getBtnSalir().addActionListener(this);
    }

    /**
     * Método central para manejar los eventos de los botones (ActionListener).
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        Object fuente = e.getSource();

        if (fuente == view.getBtnCalcular()) {
            manejarCalculo();
        } else if (fuente == view.getBtnSalir()) {
            System.exit(0);
        }
    }

    /**
     * Lógica para el botón 'Calcular' de P(A|B).
     */
    private void manejarCalculo() {
        try {
            // 1. Obtener los DOS valores esenciales de la Vista (n(A y B) y n(B))
            String casosAyBStr = view.getCasosAyBText();
            String casosBStr = view.getCasosBText();

            // 2. Convertir el valor del texto a entero
            int casosAyB = Integer.parseInt(casosAyBStr);
            int casosB = Integer.parseInt(casosBStr);

            // 3. Validación de la Condición (Casos Totales del nuevo espacio muestral)
            if (casosB <= 0) {
                view.setResultado(0.0);
                view.mostrarMensajeError("Los casos de la condición (n(B)) deben ser mayores que cero.");
                return;
            }

            // 4. Validación de la Intersección
            if (casosAyB < 0 || casosAyB > casosB) {
                view.setResultado(0.0);
                view.mostrarMensajeError(
                        "Los casos de la Intersección (n(A y B)) deben ser no negativos y no pueden ser mayores que los casos de la condición (n(B))."
                );
                return;
            }

            // 5. Actualizar el Modelo con la entrada válida
            // Asumiendo que el método del Modelo se llama setValores(int, int)
            model.setValores(casosAyB, casosB);

            // 6. Realizar el cálculo
            // Si su método en el Modelo se llama 'calcularProbabilidadCondicional', úselo.
            // Si el nombre es 'calcularProbabilidad', también funciona si el Modelo es el propuesto:
            double probabilidad = model.calcularProbabilidadCondicional();
            // Si hay error de compilación aquí, cámbielo por:
            // double probabilidad = model.calcularProbabilidad();

            // 7. Mostrar el resultado en la Vista
            view.setResultado(probabilidad);

        } catch (NumberFormatException ex) {
            // Manejar si el usuario ingresó texto vacío o caracteres no numéricos
            view.mostrarMensajeError("Por favor, ingrese números enteros válidos en todos los campos.");
        }
    }
}