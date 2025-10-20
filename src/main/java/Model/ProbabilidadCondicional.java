package Model;

public class ProbabilidadCondicional {
    private int casosAInterseccionB; // Casos favorables a (A y B)
    private int casosB;              // Casos favorables a B (la condición)

    public ProbabilidadCondicional() {
        this.casosAInterseccionB = 0;
        this.casosB = 0;
    }

    /**
     * Establece los valores esenciales para el cálculo de P(A|B).
     * @param casosAyB Número de veces que ocurren A y B juntos.
     * @param casosB Número de veces que ocurre B (el nuevo espacio muestral).
     */
    public void setValores(int casosAyB, int casosB) {
        this.casosAInterseccionB = casosAyB;
        this.casosB = casosB;
    }

    /**
     * Calcula la probabilidad condicional P(A|B) = Casos(A y B) / Casos(B).
     * El evento B define el 'nuevo' espacio muestral.
     */
    public double calcularProbabilidadCondicional() {
        // La condición B debe tener casos > 0 para poder dividir
        if (casosB <= 0) {
            System.err.println("Error: Los casos para la condición B deben ser positivos.");
            return 0.0;
        }

        // El casting es necesario para obtener un resultado de punto flotante
        return (double) casosAInterseccionB / casosB;
    }

    // Getters opcionales
    public int getCasosAInterseccionB() {
        return casosAInterseccionB;
    }

    public int getCasosB() {
        return casosB;
    }
}
