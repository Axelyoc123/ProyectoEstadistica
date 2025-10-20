package Controller;

import Model.AgrupacionDeDatos;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class agrupacionDeDatosController {

    public Map<String, Object> procesarCalculos(String rawValores, String rawFrecuencias, boolean esAgrupado) {

        Map<String, Object> errorResult = new HashMap<>();

        List<Double> valores = this.convertirA_ListaDoble(rawValores);
        List<Double> frecuencias = this.convertirA_ListaDoble(rawFrecuencias);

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

    private List<Double> convertirA_ListaDoble(String rawInput) {
        if (rawInput == null || rawInput.trim().isEmpty()) {
            return new ArrayList<>();
        }

        return Arrays.stream(rawInput.split("[\\s,;]+"))
                .filter((s) -> !s.isEmpty())
                .map((s) -> {
                    try {
                        return Double.parseDouble(s.trim());
                    } catch (NumberFormatException var2) {
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }
}