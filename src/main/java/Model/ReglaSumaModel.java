package Model;

/**
 * Modelo para la Regla de la Suma de Probabilidad (P(A o B)).
 * Fórmula: P(A U B) = P(A) + P(B) - P(A ∩ B).
 */
public class ReglaSumaModel { // Cambiado a ReglaSumaModel para consistencia
    private int casosFavorablesA;
    private int casosFavorablesB;
    private int Interseccion;
    private int casosTotales;

    public ReglaSumaModel() {
        this.casosFavorablesA = 0;
        this.casosFavorablesB = 0;
        this.Interseccion = 0;
        this.casosTotales = 0;
    }

    public void setValores(int favorablesA, int favorablesB, int interseccion, int totales) {
        this.casosFavorablesA = favorablesA;
        this.casosFavorablesB = favorablesB;
        this.Interseccion = interseccion;
        this.casosTotales = totales;
    }

    /**
     * Calcula la probabilidad P(A o B). Devuelve un valor decimal (0.0 a 1.0).
     */
    public double calcularProbabilidad() {
        if (casosTotales <= 0) {
            return 0.0;
        }

        double nS = (double) casosTotales;

        // CORRECCIÓN: Asegurar la división de punto flotante casteando el numerador a double.
        double pA = (double) casosFavorablesA / nS;
        double pB = (double) casosFavorablesB / nS;
        double pI = (double) Interseccion / nS;

        // Aplicar la Regla de la Suma
        double Resultado = pA + pB - pI;

        return Resultado;
    }

    // Getters omitidos por brevedad, asumiendo que son los mismos que ya tenías.
}