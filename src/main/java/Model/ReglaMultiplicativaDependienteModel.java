package Model;

/**
 * Modelo para la Regla Multiplicativa de Eventos DEPENDIENTES:
 * P(A y B) = P(A) * P(B|A).
 */
public class ReglaMultiplicativaDependienteModel {
    private int favorablesA;        // n(A)
    private int totalesIniciales;   // n(S)
    private int favorablesBDespuesA; // n(B|A)
    private int totalesRestantes;   // n(S|A)

    public ReglaMultiplicativaDependienteModel() {
        this.favorablesA = 0;
        this.totalesIniciales = 0;
        this.favorablesBDespuesA = 0;
        this.totalesRestantes = 0;
    }

    /**
     * Establece los cuatro valores esenciales para el cálculo dependiente.
     */
    public void setValores(int favA, int totS, int favBDespuesA, int totSRestante) {
        this.favorablesA = favA;
        this.totalesIniciales = totS;
        this.favorablesBDespuesA = favBDespuesA;
        this.totalesRestantes = totSRestante;
    }

    /**
     * Calcula la probabilidad de A: P(A).
     */
    private double calcularProbabilidadA() {
        if (totalesIniciales <= 0) return 0.0;
        return (double) favorablesA / totalesIniciales;
    }

    /**
     * Calcula la probabilidad de B dado A: P(B|A).
     */
    private double calcularProbabilidadCondicional() {
        if (totalesRestantes <= 0) return 0.0;
        return (double) favorablesBDespuesA / totalesRestantes;
    }

    /**
     * Calcula la probabilidad de la intersección: P(A y B) = P(A) * P(B|A).
     */
    public double calcularProbabilidadInterseccion() {
        double pA = calcularProbabilidadA();
        double pB_dado_A = calcularProbabilidadCondicional();

        return pA * pB_dado_A;
    }
}