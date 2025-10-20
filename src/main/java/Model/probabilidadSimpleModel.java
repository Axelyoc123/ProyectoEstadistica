package Model;

public class probabilidadSimpleModel {
    private int casosFavorables;
    private int casosTotales;

    public probabilidadSimpleModel() {
        this.casosFavorables = 0;
        this.casosTotales = 0;
    }

    /**
     * Establece los valores esenciales para el cálculo de la probabilidad.
     */
    public void setValores(int favorables, int totales) {
        this.casosFavorables = favorables;
        this.casosTotales = totales;
    }

    /**
     * Calcula la probabilidad P = (Casos Favorables) / (Casos Totales).
     */
    public double calcularProbabilidad() {
        if (casosTotales <= 0) {
            return 0.0;
        }
        return (double) casosFavorables / casosTotales;
    }

    // Nota: Los getters no son estrictamente necesarios para el main.java.Controller
    // en este diseño, pero se mantienen por si el View o main.java.Controller los necesitan.
    public int getCasosFavorables() {
        return casosFavorables;
    }

    public int getCasosTotales() {
        return casosTotales;
    }
}