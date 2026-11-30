package com.automation.utils;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class ExcelUtils {
    private ExcelUtils() {
    }

    public static List<Map<String, String>> readRows(Path path, String sheetName) throws IOException {
        try (InputStream input = Files.newInputStream(path);
             Workbook workbook = WorkbookFactory.create(input)) {
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new IOException("Worksheet not found: " + sheetName + " in " + path);
            }
            if (sheet.getPhysicalNumberOfRows() == 0) {
                throw new IOException("Worksheet is empty: " + sheetName + " in " + path);
            }

            DataFormatter formatter = new DataFormatter(Locale.ROOT);
            FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();
            Row headerRow = sheet.getRow(sheet.getFirstRowNum());
            if (headerRow == null || headerRow.getLastCellNum() < 1) {
                throw new IOException("Worksheet has no header row: " + sheetName);
            }

            List<String> headers = new ArrayList<>();
            for (int column = 0; column < headerRow.getLastCellNum(); column++) {
                String header = format(headerRow.getCell(column), formatter, evaluator).trim();
                if (header.isBlank()) {
                    throw new IOException("Blank column header at index " + column + " in sheet " + sheetName);
                }
                headers.add(header);
            }

            List<Map<String, String>> rows = new ArrayList<>();
            for (int rowIndex = sheet.getFirstRowNum() + 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
                Row row = sheet.getRow(rowIndex);
                if (row == null) {
                    continue;
                }
                Map<String, String> values = new LinkedHashMap<>();
                boolean populated = false;
                for (int column = 0; column < headers.size(); column++) {
                    Cell cell = row.getCell(column, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
                    String value = format(cell, formatter, evaluator);
                    populated |= !value.isBlank();
                    values.put(headers.get(column), value);
                }
                if (populated) {
                    rows.add(values);
                }
            }
            return rows;
        }
    }

    private static String format(Cell cell, DataFormatter formatter, FormulaEvaluator evaluator) {
        return cell == null ? "" : formatter.formatCellValue(cell, evaluator);
    }
}
