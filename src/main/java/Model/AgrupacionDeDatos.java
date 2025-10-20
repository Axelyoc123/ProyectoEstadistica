package Model;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Modelo completo para Medidas de Tendencia Central y Dispersión.
 * Soporta datos No Agrupados y Agrupados.
 */
public class AgrupacionDeDatos {

    public static Map<String, Object> CalcularTodo(List<Double> valores, List<Double> frecuencias) {
        Map<String, Object> resultados = new HashMap<>();
        boolean esAgrupado = frecuencias != null && !frecuencias.isEmpty() && valores.size() == frecuencias.size();

        if (valores.isEmpty()) {
            return resultados;
        }

        // Determinar Minima y Maxima al inicio
        double minima = Collections.min(valores);
        double maxima = Collections.max(valores);

        // --- 1. CÁLCULOS DE TENDENCIA CENTRAL Y AUXILIARES ---

        double promedio;
        double nTotal; // Cantidad Total de Datos (N)

        if (esAgrupado) {
            nTotal = frecuencias.stream().mapToDouble(Double::doubleValue).sum();
            promedio = calcularMediaAgrupada(valores, frecuencias);
            resultados.put("Modo_Datos", "AGRUPADOS");
        } else {
            nTotal = valores.size();
            promedio = calcularMediaAritmetica(valores);
            resultados.put("Modo_Datos", "NO_AGRUPADOS");
        }

        // Incluir siempre Minima, Maxima y N total en el resultado
        resultados.put("N_Total", nTotal);
        resultados.put("Minima", minima);
        resultados.put("Maxima", maxima);

        // Medidas de Tendencia Central
        resultados.put("Promedio", promedio);
        resultados.put("Mediana", CalcularMediana(valores));
        // Aquí se requiere el método calcularModa
        resultados.put("Moda", formatearModas(calcularModa(valores), (int)nTotal));
        resultados.put("Mitad del rango", calcularMitadRango(minima, maxima));

        // --- 2. CÁLCULOS DE DISPERSIÓN ---

        double varianza = esAgrupado ?
                calcularVarianzaAgrupada(valores, frecuencias, promedio, nTotal) :
                calcularVarianzaNoAgrupada(valores, promedio, nTotal);

        double desviacionEstandar = Math.sqrt(varianza);

        // Medidas de Dispersión
        resultados.put("Varianza", varianza);
        resultados.put("DesviacionEstandar", desviacionEstandar);
        resultados.put("Rango", calcularRango(minima, maxima));
        resultados.put("CV", calcularCoeficienteVariacion(desviacionEstandar, promedio));

        return resultados;
    }

    // ===============================================
    // --- MÉTODOS DE CÁLCULO (Completos) ---
    // ===============================================

    private static double calcularMediaAritmetica(List<Double> valores) {
        double suma = valores.stream().mapToDouble(Double::doubleValue).sum();
        return suma / valores.size();
    }

    private static double calcularMediaAgrupada(List<Double> valores, List<Double> frecuencias) {
        double sumatoriaProductos = 0.0;
        double sumaFrecuencias = 0.0;
        for (int i = 0; i < valores.size(); ++i) {
            sumatoriaProductos += valores.get(i) * frecuencias.get(i);
            sumaFrecuencias += frecuencias.get(i);
        }
        return (sumaFrecuencias == 0.0) ? 0.0 : sumatoriaProductos / sumaFrecuencias;
    }

    /**
     * MÉTODO FALTANTE (AHORA INCLUIDO)
     * Calcula la moda para datos no agrupados (el valor o valores más frecuentes).
     */
    private static List<Double> calcularModa(List<Double> valores) {
        if (valores.isEmpty()) return new ArrayList<>();
        Map<Double, Integer> frecuencias = new HashMap<>();
        for (double d : valores) {
            frecuencias.put(d, frecuencias.getOrDefault(d, 0) + 1);
        }

        List<Double> modas = new ArrayList<>();
        int maxFrecuencia = 0;
        for (Map.Entry<Double, Integer> entry : frecuencias.entrySet()) {
            int frecuenciaActual = entry.getValue();
            if (frecuenciaActual > maxFrecuencia) {
                maxFrecuencia = frecuenciaActual;
                modas.clear();
                modas.add(entry.getKey());
            } else if (frecuenciaActual == maxFrecuencia) {
                modas.add(entry.getKey());
            }
        }
        return (maxFrecuencia <= 1) ? new ArrayList<>() : modas;
    }

    private static String formatearModas(List<Double> modas, int totalElementos) {
        if (modas.isEmpty()) return "Sin moda";
        if (modas.size() == totalElementos) return "Multimodal";

        String resultado = modas.stream()
                .map(d -> String.format("%.2f", d))
                .collect(Collectors.joining(", "));

        return modas.size() == 1 ? resultado + " (Unimodal)" : resultado + " (Multimodal)";
    }

    private static double calcularMitadRango(double min, double max) {
        return (min + max) / 2.0;
    }

    // --- Varianza Ajustada ---
    private static double calcularVarianzaNoAgrupada(List<Double> valores, double promedio, double nTotal) {
        if (nTotal <= 1) return 0.0;
        double sumaCuadrados = valores.stream()
                .mapToDouble(x -> Math.pow(x - promedio, 2))
                .sum();
        return sumaCuadrados / (nTotal - 1);
    }

    private static double calcularVarianzaAgrupada(List<Double> valores, List<Double> frecuencias, double promedio, double nTotal) {
        if (valores.size() != frecuencias.size()) return 0.0;

        double sumaCuadradosPonderados = 0.0;

        for (int i = 0; i < valores.size(); ++i) {
            double xi = valores.get(i);
            double fi = frecuencias.get(i);
            sumaCuadradosPonderados += Math.pow(xi - promedio, 2) * fi;
        }

        return (nTotal <= 1) ? 0.0 : sumaCuadradosPonderados / (nTotal - 1);
    }

    private static double calcularRango(double min, double max) {
        return max - min;
    }

    private static double calcularCoeficienteVariacion(double desviacionEstandar, double promedio) {
        if (promedio == 0.0) return 0.0;
        return (desviacionEstandar / promedio) * 100.0;
    }

    /**
     * MÉTODO FALTANTE (AHORA INCLUIDO)
     * Calcula la mediana para datos no agrupados.
     */
    private static double CalcularMediana(List<Double> valores) {
        if (valores.isEmpty()) return 0.0;
        List<Double> OrdenValores = new ArrayList<>(valores);
        Collections.sort(OrdenValores);
        int cantidadDatos = OrdenValores.size();
        if (cantidadDatos % 2 != 0) {
            return OrdenValores.get(cantidadDatos / 2);
        } else {
            return (OrdenValores.get(cantidadDatos / 2 - 1) + OrdenValores.get(cantidadDatos / 2)) / 2.0;
        }
    }
}