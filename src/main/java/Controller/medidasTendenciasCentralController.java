package Controller;

import Model.MedidasTendenciaCentral;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class medidasTendenciasCentralController {
    public Map<String, Object> procesarCalculos(String rawValores, String rawPorcentajes) {
        List<Double> valores = this.convertirA_ListaDoble(rawValores);
        List<Double> Porcentajes = this.convertirA_ListaDoble(rawPorcentajes);
        if (valores.isEmpty()) {
            Map<String, Object> errorResult = new HashMap();
            errorResult.put("Error", "Debe ingresar valores numéricos.");
            return errorResult;
        } else {
            return MedidasTendenciaCentral.CalcularMedidas(valores, Porcentajes);
        }
    }

    private List<Double> convertirA_ListaDoble(String rawInput) {
        return (List<Double>)(rawInput != null && !rawInput.trim().isEmpty() ? (List)Arrays.stream(rawInput.split("[\\s,;]+")).filter((s) -> !s.isEmpty()).map((s) -> {
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException var2) {
                System.err.println("Advertencia: Se ignoró el valor no numérico: " + s);
                return null;
            }
        }).filter(Objects::nonNull).collect(Collectors.toList()) : new ArrayList());
    }
}
