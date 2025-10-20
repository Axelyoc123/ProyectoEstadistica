package Controller;

import Model.AgrupacionDeDatos;
import Model.RegresionCorrelacion;
import Util.ExcelGenerator; // Nuevo generador de Excel
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Controlador para gestionar operaciones de cálculo de datos bivariados (Regresión y Correlación)
 * y operaciones de datos univariados (Agrupación/Dispersión).
 */
public class regresionCorrelacionController {

    // --- Métodos Auxiliares ---

    /**
     * Convierte una cadena de entrada a lista de Double.
     */
    private List<Double> convertirA_ListaDoble(String rawInput) {
        if (rawInput == null || rawInput.trim().isEmpty()) {
            return new ArrayList<>();
        }

        return Arrays.stream(rawInput.split("[\\s,;]+"))
                .filter(s -> !s.isEmpty())
                .map(s -> {
                    try {
                        return Double.parseDouble(s.trim());
                    } catch (NumberFormatException e) {
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    // --- Regresión y Correlación ---

    /**
     * Procesa cálculos de Regresión y Correlación para X e Y.
     */
    public Map<String, Object> procesarRegresionCorrelacion(String rawX, String rawY) {
        List<Double> X = convertirA_ListaDoble(rawX);
        List<Double> Y = convertirA_ListaDoble(rawY);

        Map<String, Object> errorResult = new HashMap<>();
        if (X.isEmpty() || Y.isEmpty()) {
            errorResult.put("Error", "Debe ingresar valores numéricos para ambas variables (X y Y).");
            return errorResult;
        }
        if (X.size() != Y.size()) {
            errorResult.put("Error", "El número de elementos en X y Y debe ser idéntico.");
            return errorResult;
        }

        return RegresionCorrelacion.CalcularTodo(X, Y);
    }

    /**
     * Genera un archivo Excel con los datos y diagrama de dispersión.
     */
    public String generarArchivoExcel(Map<String, Object> resultados, String rutaArchivo) {

        if (!rutaArchivo.toLowerCase().endsWith(".xlsx")) {
            rutaArchivo += ".xlsx";
        }

        return ExcelGenerator.generarExcelDispersion(resultados, rutaArchivo);
    }

    // --- Agrupación de Datos ---

    public Map<String, Object> procesarCalculos(String rawValores, String rawFrecuencias, boolean esAgrupado) {
        Map<String, Object> errorResult = new HashMap<>();

        List<Double> valores = convertirA_ListaDoble(rawValores);
        List<Double> frecuencias = convertirA_ListaDoble(rawFrecuencias);

        if (valores.isEmpty()) {
            errorResult.put("Error", "Debe ingresar valores numéricos principales (xi o marcas de clase).");
            return errorResult;
        }

        if (esAgrupado) {
            if (frecuencias.isEmpty()) {
                errorResult.put("Error", "Debe ingresar frecuencias (fi) para el modo Agrupado.");
                return errorResult;
            }
            if (valores.size() != frecuencias.size()) {
                errorResult.put("Error", "El número de valores/marcas de clase y frecuencias debe ser el mismo.");
                return errorResult;
            }
            return AgrupacionDeDatos.CalcularTodo(valores, frecuencias);
        } else {
            return AgrupacionDeDatos.CalcularTodo(valores, null);
        }
    }
}
