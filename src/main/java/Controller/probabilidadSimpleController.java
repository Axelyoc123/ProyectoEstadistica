package Controller;

import Model.probabilidadSimpleModel;
import Views.ProbabilidadSimpleView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// El controlador debe implementar ActionListener para escuchar los botones
public class probabilidadSimpleController implements ActionListener {
    private probabilidadSimpleModel model;
    private ProbabilidadSimpleView view;

    public probabilidadSimpleController(probabilidadSimpleModel model, ProbabilidadSimpleView view) {
        this.model = model;
        this.view = view;

        // Conectar los botones de la Vista con el Controlador
        this.view.getBtnCalcular().addActionListener(this);
        this.view.getBtnSalir().addActionListener(this);
    }

    /**
     * Método central para manejar los eventos de los botones (ActionListener).
     */
    @Override // Agregamos la anotación @Override para implementar correctamente la interfaz
    public void actionPerformed(ActionEvent e){
        // Determinamos qué botón fue presionado
        Object fuente = e.getSource();

        if (fuente == view.getBtnCalcular()) {
            manejarCalculo();
        } else if (fuente == view.getBtnSalir()) {
            System.exit(0); // Cierra la aplicación
        }
    }

    /**
     * Lógica para el botón 'Calcular'.
     * Valida la entrada y coordina el cálculo entre el Modelo y la Vista.
     */
    private void manejarCalculo() {
        try {
            // CORRECCIÓN: Obtenemos el texto usando los getters correctos de la Vista
            String favorablesStr = view.getCasosFavorablesText();
            String totalesStr = view.getCasosTotalesText();

            // Convertimos el valor del texto a entero (aquí puede ocurrir NumberFormatException)
            int favorables = Integer.parseInt(favorablesStr);
            int totales = Integer.parseInt(totalesStr);

            // Validación de los Casos Totales
            if (totales <= 0) {
                view.setResultado(0.0); // Limpiamos el campo y mostramos error
                view.mostrarMensajeError("Los casos totales deben ser mayores que cero.");
                return;
            }

            // Validación de los Casos Favorables
            if (favorables < 0 || favorables > totales) {
                view.setResultado(0.0); // Limpiamos el campo y mostramos error
                view.mostrarMensajeError("Los casos favorables deben ser positivos y no mayores que los casos totales (" + totales + ").");
                return;
            }

            // Actualizar el Modelo con la entrada válida
            model.setValores(favorables, totales);

            // Realizar el cálculo
            double probabilidad = model.calcularProbabilidad();

            // Mostrar el resultado en la Vista
            view.setResultado(probabilidad);

        } catch (NumberFormatException ex) {
            // Manejar si el usuario ingresó texto vacío o caracteres no numéricos
            view.mostrarMensajeError("Por favor, ingrese números enteros válidos en ambos campos.");
        }
    }
}