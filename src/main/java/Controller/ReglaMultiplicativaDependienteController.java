package Controller;

import Model.ReglaMultiplicativaDependienteModel;
import Views.ReglaMultiplicativaDependienteView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ReglaMultiplicativaDependienteController implements ActionListener {
    private ReglaMultiplicativaDependienteModel model;
    private ReglaMultiplicativaDependienteView view;

    public ReglaMultiplicativaDependienteController(ReglaMultiplicativaDependienteModel model, ReglaMultiplicativaDependienteView view) {
        this.model = model;
        this.view = view;

        // Conectar los botones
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

    /**
     * Lógica principal para obtener, validar y calcular la probabilidad de la intersección dependiente.
     */
    private void manejarCalculo() {
        try {
            // 1. Obtener los CUATRO valores de la Vista
            int favA = Integer.parseInt(view.getFavorablesAText());
            int totS = Integer.parseInt(view.getTotalesInicialesText());
            int favB_dado_A = Integer.parseInt(view.getFavorablesBDespuesAText());
            int totSRestante = Integer.parseInt(view.getTotalesRestantesText());

            // 2. Validación de Casos Totales (Deben ser positivos)
            if (totS <= 0 || totSRestante <= 0) {
                view.setResultado(0.0);
                view.mostrarMensajeError("Los casos totales (iniciales y restantes) deben ser mayores que cero.");
                return;
            }

            // 3. Validación de Casos Favorables
            if (favA < 0 || favA > totS || favB_dado_A < 0 || favB_dado_A > totSRestante) {
                view.setResultado(0.0);
                view.mostrarMensajeError(
                        "Los casos favorables no pueden ser negativos ni mayores que sus respectivos casos totales."
                );
                return;
            }

            // 4. Validación Lógica (Los totales restantes deben ser menores o iguales a los iniciales)
            if (totSRestante > totS) {
                view.setResultado(0.0);
                view.mostrarMensajeError(
                        "Los casos totales restantes no pueden ser mayores que los casos totales iniciales."
                );
                return;
            }

            // 5. Actualizar el Modelo con la entrada válida
            model.setValores(favA, totS, favB_dado_A, totSRestante);

            // 6. Realizar el cálculo
            double probabilidad = model.calcularProbabilidadInterseccion();

            // 7. Mostrar el resultado en la Vista
            view.setResultado(probabilidad);

        } catch (NumberFormatException ex) {
            view.mostrarMensajeError("Por favor, ingrese números enteros válidos en todos los campos.");
        }
    }
}