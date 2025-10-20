package Controller;

import Model.ReglaMultiplicativaIndependienteModel;
import Views.ReglaMultiplicativaIndependienteView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ReglaMultiplicativaIndependienteController implements ActionListener {
    private ReglaMultiplicativaIndependienteModel model;
    private ReglaMultiplicativaIndependienteView view;

    public ReglaMultiplicativaIndependienteController(ReglaMultiplicativaIndependienteModel model, ReglaMultiplicativaIndependienteView view) {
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
     * Lógica principal para obtener, validar y calcular la probabilidad de la intersección.
     */
    private void manejarCalculo() {
        try {
            // 1. Obtener los CUATRO valores de la Vista
            int favA = Integer.parseInt(view.getFavorablesAText());
            int totA = Integer.parseInt(view.getTotalesAText());
            int favB = Integer.parseInt(view.getFavorablesBText());
            int totB = Integer.parseInt(view.getTotalesBText());

            // 2. Validación de los casos totales
            if (totA <= 0 || totB <= 0) {
                view.setResultado(0.0);
                view.mostrarMensajeError("Los casos totales para ambos eventos (n(S_A) y n(S_B)) deben ser mayores que cero.");
                return;
            }

            // 3. Validación de casos favorables
            if (favA < 0 || favA > totA || favB < 0 || favB > totB) {
                view.setResultado(0.0);
                view.mostrarMensajeError(
                        "Los casos favorables deben ser no negativos y no pueden ser mayores que sus respectivos casos totales."
                );
                return;
            }

            // 4. Actualizar el Modelo con la entrada válida
            model.setValores(favA, totA, favB, totB);

            // 5. Realizar el cálculo
            double probabilidad = model.calcularProbabilidadInterseccion();

            // 6. Mostrar el resultado en la Vista
            view.setResultado(probabilidad);

        } catch (NumberFormatException ex) {
            view.mostrarMensajeError("Por favor, ingrese números enteros válidos en todos los campos.");
        }
    }
}