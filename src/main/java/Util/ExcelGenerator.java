package Util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xddf.usermodel.chart.*;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class ExcelGenerator {

    public static String generarExcelDispersion(Map<String, Object> resultados, String rutaArchivo) {

        @SuppressWarnings("unchecked")
        List<Double> X = (List<Double>) resultados.get("ListaX");
        @SuppressWarnings("unchecked")
        List<Double> Y = (List<Double>) resultados.get("ListaY");

        if (X == null || Y == null || X.isEmpty() || X.size() != Y.size()) {
            return "Error interno: Listas de datos X/Y inválidas o no encontradas.";
        }

        int n = X.size();

        // --- Calcular regresión lineal X vs Y ---
        double sumX = 0, sumY = 0, sumXY = 0, sumX2 = 0;
        for (int i = 0; i < n; i++) {
            sumX += X.get(i);
            sumY += Y.get(i);
            sumXY += X.get(i) * Y.get(i);
            sumX2 += X.get(i) * X.get(i);
        }
        double mXY = (n * sumXY - sumX * sumY) / (n * sumX2 - sumX * sumX);
        double bXY = (sumY - mXY * sumX) / n;
        double meanY = sumY / n;
        double ssTot = 0, ssRes = 0;
        for (int i = 0; i < n; i++) {
            double yi = Y.get(i);
            double yiPred = mXY * X.get(i) + bXY;
            ssTot += (yi - meanY) * (yi - meanY);
            ssRes += (yi - yiPred) * (yi - yiPred);
        }
        double r2XY = 1 - ssRes / ssTot;

        // --- Calcular regresión lineal Y vs X ---
        double sumY2 = 0, sumYX = 0, sumX2forYX = 0;
        for (int i = 0; i < n; i++) {
            sumY2 += Y.get(i) * Y.get(i);
            sumYX += Y.get(i) * X.get(i);
            sumX2forYX += Y.get(i) * Y.get(i);
        }
        double mYX = (n * sumYX - sumX * sumY) / (n * sumY2 - sumY * sumY);
        double bYX = (sumX - mYX * sumY) / n;
        double meanX = sumX / n;
        double ssTotYX = 0, ssResYX = 0;
        for (int i = 0; i < n; i++) {
            double xi = X.get(i);
            double xiPred = mYX * Y.get(i) + bYX;
            ssTotYX += (xi - meanX) * (xi - meanX);
            ssResYX += (xi - xiPred) * (xi - xiPred);
        }
        double r2YX = 1 - ssResYX / ssTotYX;

        try (XSSFWorkbook wb = new XSSFWorkbook()) {
            XSSFSheet sheet = wb.createSheet("Dispersion_Calculada");

            // 1. Encabezados
            Row headerRow = sheet.createRow(0);
            headerRow.createCell(0).setCellValue("Variable X");
            headerRow.createCell(1).setCellValue("Variable Y");
            headerRow.createCell(2).setCellValue("Regresión XvsY");
            headerRow.createCell(3).setCellValue("Regresión YvsX");

            // 2. Escribir datos y líneas de regresión
            for (int i = 0; i < n; i++) {
                Row row = sheet.createRow(i + 1);
                row.createCell(0).setCellValue(X.get(i));
                row.createCell(1).setCellValue(Y.get(i));
                row.createCell(2).setCellValue(mXY * X.get(i) + bXY);
                row.createCell(3).setCellValue(mYX * Y.get(i) + bYX);
            }

            XSSFDrawing drawing = sheet.createDrawingPatriarch();

            // --- Gráfico 1: X vs Y ---
            XSSFClientAnchor anchor1 = drawing.createAnchor(0, 0, 0, 0, 5, 2, 22, 20);
            XSSFChart chart1 = drawing.createChart(anchor1);
            chart1.setTitleText("X vs Y con Regresión");

            XDDFChartLegend legend1 = chart1.getOrAddLegend();
            legend1.setPosition(LegendPosition.BOTTOM);

            XDDFCategoryAxis bottomAxis1 = chart1.createCategoryAxis(AxisPosition.BOTTOM);
            bottomAxis1.setTitle("X");
            XDDFValueAxis leftAxis1 = chart1.createValueAxis(AxisPosition.LEFT);
            leftAxis1.setTitle("Y");
            leftAxis1.setCrosses(AxisCrosses.AUTO_ZERO);

            XDDFDataSource<Double> xs1 = XDDFDataSourcesFactory.fromNumericCellRange(sheet,
                    new CellRangeAddress(1, n, 0, 0));
            XDDFNumericalDataSource<Double> ys1 = XDDFDataSourcesFactory.fromNumericCellRange(sheet,
                    new CellRangeAddress(1, n, 1, 1));
            XDDFNumericalDataSource<Double> ysReg1 = XDDFDataSourcesFactory.fromNumericCellRange(sheet,
                    new CellRangeAddress(1, n, 2, 2));

            XDDFScatterChartData data1 = (XDDFScatterChartData) chart1.createData(ChartTypes.SCATTER, bottomAxis1, leftAxis1);
            XDDFScatterChartData.Series seriesPoints1 = (XDDFScatterChartData.Series) data1.addSeries(xs1, ys1);
            seriesPoints1.setTitle("Puntos", null);

            XDDFScatterChartData.Series seriesReg1 = (XDDFScatterChartData.Series) data1.addSeries(xs1, ysReg1);
            seriesReg1.setTitle(String.format("Y=%.2fX+%.2f, R²=%.3f", mXY, bXY, r2XY), null);
            seriesReg1.setMarkerStyle(MarkerStyle.NONE);

            chart1.plot(data1);

            // --- Gráfico 2: Y vs X ---
            XSSFClientAnchor anchor2 = drawing.createAnchor(0, 0, 0, 0, 5, 22, 22, 40);
            XSSFChart chart2 = drawing.createChart(anchor2);
            chart2.setTitleText("Y vs X con Regresión");

            XDDFChartLegend legend2 = chart2.getOrAddLegend();
            legend2.setPosition(LegendPosition.BOTTOM);

            XDDFCategoryAxis bottomAxis2 = chart2.createCategoryAxis(AxisPosition.BOTTOM);
            bottomAxis2.setTitle("Y");
            XDDFValueAxis leftAxis2 = chart2.createValueAxis(AxisPosition.LEFT);
            leftAxis2.setTitle("X");
            leftAxis2.setCrosses(AxisCrosses.AUTO_ZERO);

            XDDFDataSource<Double> xs2 = XDDFDataSourcesFactory.fromNumericCellRange(sheet,
                    new CellRangeAddress(1, n, 1, 1));
            XDDFNumericalDataSource<Double> ys2 = XDDFDataSourcesFactory.fromNumericCellRange(sheet,
                    new CellRangeAddress(1, n, 0, 0));
            XDDFNumericalDataSource<Double> ysReg2 = XDDFDataSourcesFactory.fromNumericCellRange(sheet,
                    new CellRangeAddress(1, n, 3, 3));

            XDDFScatterChartData data2 = (XDDFScatterChartData) chart2.createData(ChartTypes.SCATTER, bottomAxis2, leftAxis2);
            XDDFScatterChartData.Series seriesPoints2 = (XDDFScatterChartData.Series) data2.addSeries(xs2, ys2);
            seriesPoints2.setTitle("Puntos", null);

            XDDFScatterChartData.Series seriesReg2 = (XDDFScatterChartData.Series) data2.addSeries(xs2, ysReg2);
            seriesReg2.setTitle(String.format("X=%.2fY+%.2f, R²=%.3f", mYX, bYX, r2YX), null);
            seriesReg2.setMarkerStyle(MarkerStyle.NONE);

            chart2.plot(data2);

            // Guardar ecuaciones en celdas
            int rowStart = n + 3;
            Row eqRow1 = sheet.createRow(rowStart);
            eqRow1.createCell(0).setCellValue("X vs Y: Y = mX + b");
            eqRow1.createCell(1).setCellValue(String.format("Y=%.4fX+%.4f, R²=%.3f", mXY, bXY, r2XY));

            Row eqRow2 = sheet.createRow(rowStart + 1);
            eqRow2.createCell(0).setCellValue("Y vs X: X = mY + b");
            eqRow2.createCell(1).setCellValue(String.format("X=%.4fY+%.4f, R²=%.3f", mYX, bYX, r2YX));

            try (FileOutputStream fileOut = new FileOutputStream(rutaArchivo)) {
                wb.write(fileOut);
            }

            return "Guartado correctamente en la ruta: " + rutaArchivo;

        } catch (IOException e) {
            return "Error al escribir el archivo Excel: " + e.getMessage();
        } catch (Exception e) {
            return "Error inesperado al generar el gráfico: " + e.getMessage();
        }
    }
}
