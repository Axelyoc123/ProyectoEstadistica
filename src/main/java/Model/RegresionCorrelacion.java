package Model;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * Modelo para calcular Covarianza, Coeficiente de Correlación y las Rectas de Regresión
 * por Mínimos Cuadrados para un conjunto de datos bivariados (X, Y).
 */
public class RegresionCorrelacion {

    /**
     * Asegura que el valor sea un número finito. Si es NaN o Infinity, devuelve 0.0.
     */
    private static double checkFinite(double valor) {
        if (Double.isInfinite(valor) || Double.isNaN(valor)) {
            return 0.0;
        }
        return valor;
    }

    /**
     * Calcula todas las medidas de regresión y correlación lineal simple.
     * @param X Lista de valores para la variable X.
     * @param Y Lista de valores para la variable Y.
     * @return Mapa que contiene todos los resultados estadísticos y las listas de datos.
     */
    public static Map<String, Object> CalcularTodo(List<Double> X, List<Double> Y) {
        Map<String, Object> resultados = new HashMap<>();

        if (X.size() != Y.size() || X.isEmpty()) {
            resultados.put("Error", "Las listas X y Y deben tener la misma cantidad de elementos y no deben estar vacías.");
            return resultados;
        }

        int n = X.size();

        // --- 1. Cálculos de Medias y Desviaciones Estándar ---
        double mediaX = calcularMedia(X);
        double mediaY = calcularMedia(Y);

        double desviacionEstandarX = calcularDesviacionEstandar(X, mediaX, n);
        double desviacionEstandarY = calcularDesviacionEstandar(Y, mediaY, n);

        // --- 2. Cálculos de Covarianza y Correlación ---
        double covarianzaXY = calcularCovarianza(X, Y, mediaX, mediaY, n);
        double coeficienteCorrelacion = calcularCoeficienteCorrelacion(covarianzaXY, desviacionEstandarX, desviacionEstandarY);

        // --- 3. Rectas de Regresión (Mínimos Cuadrados) ---

        // Regresión de Y sobre X (Y = a + bX)
        double bYX = calcularPendienteRegresion(covarianzaXY, desviacionEstandarX);
        double aYX = mediaY - bYX * mediaX;

        // Regresión de X sobre Y (X = a + bY)
        double bXY = calcularPendienteRegresion(covarianzaXY, desviacionEstandarY);
        double aXY = mediaX - bXY * mediaY;

        aYX = checkFinite(aYX);
        bYX = checkFinite(bYX);
        aXY = checkFinite(aXY);
        bXY = checkFinite(bXY);


        // --- 4. Almacenar Resultados ---

        resultados.put("MediaX", mediaX);
        resultados.put("MediaY", mediaY);
        resultados.put("CovarianzaXY", covarianzaXY);
        resultados.put("DesviacionEstandarX", desviacionEstandarX);
        resultados.put("DesviacionEstandarY", desviacionEstandarY);
        resultados.put("RelacionCorrelacion", coeficienteCorrelacion); // Dejar como Double
        resultados.put("CoeficienteDeterminacion", Math.pow(coeficienteCorrelacion, 2));

        // Recta Y sobre X
        resultados.put("aYX", aYX); // Coeficiente para predicción
        resultados.put("bYX", bYX); // Coeficiente para predicción
        resultados.put("Recta_Y_sobre_X", String.format("Y = %.3f + %.3fX", aYX, bYX));

        // Recta X sobre Y
        resultados.put("aXY", aXY); // Coeficiente para predicción
        resultados.put("bXY", bXY); // Coeficiente para predicción
        resultados.put("Recta_X_sobre_Y", String.format("X = %.3f + %.3fY", aXY, bXY));

        // --- 5. Listas de Datos para Exportación (Excel) ---
        resultados.put("ListaX", X);
        resultados.put("ListaY", Y);

        return resultados;
    }

    // Métodos auxiliares de cálculo (se mantienen sin cambios)...

    private static double calcularMedia(List<Double> valores) {
        return valores.stream().mapToDouble(Double::doubleValue).sum() / valores.size();
    }

    private static double calcularDesviacionEstandar(List<Double> valores, double media, int n) {
        if (n <= 1) return 0.0;
        double sumaCuadrados = valores.stream()
                .mapToDouble(x -> Math.pow(x - media, 2))
                .sum();
        return Math.sqrt(sumaCuadrados / (n));
    }

    private static double calcularCovarianza(List<Double> X, List<Double> Y, double mediaX, double mediaY, int n) {
        if (n <= 1) return 0.0;
        double sumatoria = 0.0;
        for (int i = 0; i < n; i++) {
            sumatoria += (X.get(i) - mediaX) * (Y.get(i) - mediaY);
        }
        return sumatoria / (n);
    }

    private static double calcularCoeficienteCorrelacion(double covarianza, double dsX, double dsY) {
        if (dsX == 0.0 || dsY == 0.0) return 0.0;
        return covarianza / (dsX * dsY);
    }

    private static double calcularPendienteRegresion(double covarianza, double desviacionEstandarIndependiente) {
        double varianzaIndependiente = Math.pow(desviacionEstandarIndependiente, 2);
        if (varianzaIndependiente == 0.0) return 0.0;
        return covarianza / varianzaIndependiente;
    }
}