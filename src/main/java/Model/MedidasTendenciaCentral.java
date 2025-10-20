//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package Model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MedidasTendenciaCentral {
    public static Map<String, Object> CalcularMedidas(List<Double> valores, List<Double> porcentajes) {
        Map<String, Object> resultados = new HashMap();
        resultados.put("Media Aritmetica", calcularMediaAritmetica(valores));
        resultados.put("Mediana", CalcularMediana(valores));
        resultados.put("Mitad del rango", calcularMitadRango(valores));
        if (valores.size() == porcentajes.size() && !valores.isEmpty()) {
            resultados.put("Media Ponderada", calcularMediaPonderada(valores, porcentajes));
        } else {
            resultados.put("Media Ponderada", (double)0.0F);
        }

        List<Double> modas = calcularModa(valores);
        String modaTexto = formatearModas(modas, valores.size());
        resultados.put("Moda", modaTexto);
        return resultados;
    }

    private static double calcularMediaAritmetica(List<Double> valores) {
        if (valores.isEmpty()) {
            return (double)0.0F;
        } else {
            double suma = (double)0.0F;

            for(Double valor : valores) {
                suma += valor;
            }

            return suma / (double)valores.size();
        }
    }

    private static double calcularMediaPonderada(List<Double> valores, List<Double> porcentajes) {
        if (!valores.isEmpty() && valores.size() == porcentajes.size()) {
            double sumatoriaProductos = (double)0.0F;

            for(int i = 0; i < valores.size(); ++i) {
                double valor = (Double)valores.get(i);
                double porcentaje = (Double)porcentajes.get(i);
                sumatoriaProductos += valor * porcentaje;
                System.out.println(sumatoriaProductos);
            }

            return sumatoriaProductos / (double)100.0F;
        } else {
            return (double)0.0F;
        }
    }

    private static double CalcularMediana(List<Double> valores) {
        if (valores.isEmpty()) {
            return (double)0.0F;
        } else {
            List<Double> OrdenValores = new ArrayList(valores);
            Collections.sort(OrdenValores);
            int cantidadDatos = OrdenValores.size();
            if (cantidadDatos % 2 != 0) {
                return (Double)OrdenValores.get(cantidadDatos / 2);
            } else {
                double valor1 = (Double)OrdenValores.get(cantidadDatos / 2 - 1);
                double valor2 = (Double)OrdenValores.get(cantidadDatos / 2);
                return (valor1 + valor2) / (double)2.0F;
            }
        }
    }

    private static List<Double> calcularModa(List<Double> valores) {
        if (valores.isEmpty()) {
            return new ArrayList();
        } else {
            Map<Double, Integer> frecuencias = new HashMap();

            for(double d : valores) {
                frecuencias.put(d, (Integer)frecuencias.getOrDefault(d, 0) + 1);
            }

            List<Double> modas = new ArrayList();
            int maxFrecuencia = 0;

            for(Map.Entry<Double, Integer> entry : frecuencias.entrySet()) {
                int frecuenciaActual = (Integer)entry.getValue();
                if (frecuenciaActual > maxFrecuencia) {
                    maxFrecuencia = frecuenciaActual;
                    modas.clear();
                    modas.add((Double)entry.getKey());
                } else if (frecuenciaActual == maxFrecuencia) {
                    modas.add((Double)entry.getKey());
                }
            }

            if (maxFrecuencia <= 1) {
                return new ArrayList();
            } else {
                return modas;
            }
        }
    }

    private static double calcularMitadRango(List<Double> valores) {
        if (valores.isEmpty()) {
            return (double)0.0F;
        } else {
            double min = (Double)Collections.min(valores);
            double max = (Double)Collections.max(valores);
            return (min + max) / (double)2.0F;
        }
    }

    private static String formatearModas(List<Double> modas, int totalElementos) {
        if (modas.isEmpty()) {
            return "Sin moda";
        } else if (modas.size() == totalElementos) {
            return String.valueOf(modas.get(0)) + " (Unimodal)";
        } else {
            String resultado = modas.toString().replace("[", "").replace("]", "");
            return modas.size() > 1 ? resultado + " (Bimodal/Multimodal)" : resultado + " (Unimodal)";
        }
    }
}
