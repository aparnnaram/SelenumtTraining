package com.selenium.utilities;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtils {

    public static Object[][] getExcelData(String filePath, String sheetName) {
        Object[][] data = null;

        try (FileInputStream fis = new FileInputStream(filePath);
             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

            XSSFSheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new RuntimeException("Sheet not found: " + sheetName);
            }

            int totalRows = sheet.getPhysicalNumberOfRows();
            if (totalRows <= 1) {
                throw new RuntimeException("No test data available in sheet: " + sheetName);
            }

            int totalColumns = sheet.getRow(0).getPhysicalNumberOfCells();

            data = new Object[totalRows - 1][totalColumns];

            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i < totalRows; i++) {
                Row row = sheet.getRow(i);

                for (int j = 0; j < totalColumns; j++) {
                    String cellValue = "";

                    if (row != null) {
                        Cell cell = row.getCell(j);
                        cellValue = formatter.formatCellValue(cell);
                    }

                    data[i - 1][j] = cellValue;
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to read Excel file: " + filePath, e);
        }

        return data;
    }
}