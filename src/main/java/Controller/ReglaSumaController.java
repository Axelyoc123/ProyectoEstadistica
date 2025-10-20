package Controller;

import Model.ReglaSumaModel; // Nombre de clase main.java.Model ajustado
import Views.ReglaSumaView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ReglaSumaController implements ActionListener {
    private ReglaSumaModel model;
    private ReglaSumaView view;

    public ReglaSumaController(ReglaSumaModel model, ReglaSumaView view) {
        this.model = model;
        this.view = view;

        this.view.getBtnCalcular().addActionListener(this);
        this.view.getBtnSalir().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object fuente = e.getSource();

        if (fuente == view.getBtnCalcular()) {
            manejarCalculo();
        } else if (fuente == view.getBtnSalir()) {
            System.exit(0);
        }
    }

    private void manejarCalculo() {
        try {
            // 1. Obtener y convertir los CUATRO valores
            int favorablesA = Integer.parseInt(view.getCasosFavorablesAText());
            int favorablesB = Integer.parseInt(view.getCasosFavorablesBText());
            int interseccion = Integer.parseInt(view.getInterseccionText());
            int totales = Integer.parseInt(view.getCasosTotalesText());

            // 2. Validación de Casos Totales
            if (totales <= 0) {
                view.setResultado(0.0);
                view.mostrarMensajeError("Los casos totales (n(S)) deben ser mayores que cero.");
                return;
            }

            // 3. Validación de Casos Favorables (Positivos y no mayores que los totales)
            if (favorablesA < 0 || favorablesA > totales ||
                    favorablesB < 0 || favorablesB > totales ||
                    interseccion < 0 || interseccion > totales) {
                view.setResultado(0.0);
                view.mostrarMensajeError("Los casos favorables deben ser positivos y no mayores que los casos totales.");
                return;
            }

            // 4. Validación de la Intersección
            if (interseccion > favorablesA || interseccion > favorablesB) {
                view.setResultado(0.0);
                view.mostrarMensajeError("La Intersección no puede ser mayor que sus casos favorables individuales (n(A) o n(B)).");
                return;
            }

            // 5. Validación de la coherencia de la Unión (n(A U B) <= n(S))
            int casosUnion = favorablesA + favorablesB - interseccion;
            if (casosUnion > totales) {
                view.setResultado(0.0);
                view.mostrarMensajeError("Error lógico: La suma de casos favorables (n(A) + n(B) - n(A y B)) excede los casos totales.");
                return;
            }

            // 6. Actualizar el Modelo y calcular
            model.setValores(favorablesA, favorablesB, interseccion, totales);
            double probabilidad = model.calcularProbabilidad();

            // 7. Mostrar el resultado (La Vista se encarga de convertir a porcentaje)
            view.setResultado(probabilidad);

        } catch (NumberFormatException ex) {
            view.mostrarMensajeError("Por favor, ingrese números enteros válidos en todos los campos.");
        }
    }
}