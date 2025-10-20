package Model;

/**
 * Modelo para la Regla Multiplicativa de Eventos INDEPENDIENTES:
 * P(A y B) = P(A) * P(B), donde P(A) = n(A)/n(S_A) y P(B) = n(B)/n(S_B).
 */
public class ReglaMultiplicativaIndependienteModel {
    private int favorablesA;
    private int totalesA;
    private int favorablesB;
    private int totalesB;

    public ReglaMultiplicativaIndependienteModel() {
        this.favorablesA = 0;
        this.totalesA = 0;
        this.favorablesB = 0;
        this.totalesB = 0;
    }

    /**
     * Establece los cuatro valores esenciales para el cálculo.
     */
    public void setValores(int favA, int totA, int favB, int totB) {
        this.favorablesA = favA;
        this.totalesA = totA;
        this.favorablesB = favB;
        this.totalesB = totB;
    }

    /**
     * Calcula la probabilidad de A: P(A) = favA / totA.
     */
    private double calcularProbabilidadA() {
        if (totalesA <= 0) return 0.0;
        return (double) favorablesA / totalesA;
    }

    /**
     * Calcula la probabilidad de B: P(B) = favB / totB.
     */
    private double calcularProbabilidadB() {
        if (totalesB <= 0) return 0.0;
        return (double) favorablesB / totalesB;
    }

    /**
     * Calcula la probabilidad de la intersección usando la regla multiplicativa.
     */
    public double calcularProbabilidadInterseccion() {
        double pA = calcularProbabilidadA();
        double pB = calcularProbabilidadB();

        return pA * pB;
    }
}