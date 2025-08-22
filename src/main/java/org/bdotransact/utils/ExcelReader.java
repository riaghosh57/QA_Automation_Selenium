package org.bdotransact.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExcelReader {
    private Sheet sheet;

    public ExcelReader(String filePath, String sheetName) throws IOException {
        FileInputStream fis = new FileInputStream(filePath);
        Workbook workbook = new XSSFWorkbook(fis);
        this.sheet = workbook.getSheet(sheetName);
    }

    public String getPOSDataForBrand(String messageType, String entryMode, String conditionCode, String brand) {
        int brandColumn = getBrandColumnIndex(brand);
        int lastRowNum = sheet.getLastRowNum();


        for (int i = 3; i <= lastRowNum; i++) {
            Row row = sheet.getRow(i);
            if (row == null) continue;

            String xlMsgType = getCellValue(row.getCell(0));
            String xlEntryMode = getCellValue(row.getCell(1));
            String xlCondCode = getCellValue(row.getCell(2));

            if (messageType.equals(xlMsgType) && entryMode.equals(xlEntryMode) && conditionCode.equals(xlCondCode)) {

                return getCellValue(row.getCell(brandColumn));
            }
        }

        return null;
    }

    private int getBrandColumnIndex(String brand) {
        return switch (brand.toLowerCase()) {
            case "visa" -> 5;
            case "mastercard" -> 6;
            case "jcb" -> 7;
            case "amex" -> 8;
            case "diners" -> 9;
            case "upi" -> 10;
            default -> throw new IllegalArgumentException("Invalid brand: " + brand);
        };
    }

    private String getCellValue(Cell cell) {
        if (cell == null) return "";
        DataFormatter formatter = new DataFormatter();
        return formatter.formatCellValue(cell).trim(); // <- Ensures "0051" not become "51"

    }
    public Object[][] getAllRowsAsDataProvider(int startRow, int columnCount) {
        List<Object[]> dataList = new ArrayList<>();

        int lastRowNum = sheet.getLastRowNum();
        for (int i = startRow; i <= lastRowNum; i++) {
            Row row = sheet.getRow(i);
            if (row == null || isRowEmpty(row)) continue;

            Object[] rowData = new Object[columnCount];
            for (int j = 0; j < columnCount; j++) {
                Cell cell = row.getCell(j);
                rowData[j] = getCellValue(cell).trim();
            }
            dataList.add(rowData);
        }

        return dataList.toArray(new Object[0][]);
    }
    private boolean isRowEmpty(Row row) {
        if (row == null) return true;
        for (Cell cell : row) {
            if (cell != null && !getCellValue(cell).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public Map<String, String> loadResponseActionCodeMap(String responseCodeHeader, String actionCodeHeader) {
        Map<String, String> map = new HashMap<>();

        Row headerRow = sheet.getRow(0);
        if (headerRow == null) {
            throw new IllegalArgumentException("Header row is missing in sheet.");
        }

        int responseCol = -1;
        int actionCol = -1;

        for (Cell cell : headerRow) {
            String header = getCellValue(cell);
            if (header.equalsIgnoreCase(responseCodeHeader)) {
                responseCol = cell.getColumnIndex();
            } else if (header.equalsIgnoreCase(actionCodeHeader)) {
                actionCol = cell.getColumnIndex();
            }
        }

        if (responseCol == -1 || actionCol == -1) {
            throw new IllegalArgumentException("Headers not found: " + responseCodeHeader + ", " + actionCodeHeader);
        }

        int lastRowNum = sheet.getLastRowNum();
        for (int i = 1; i <= lastRowNum; i++) {
            Row row = sheet.getRow(i);
            if (row == null || isRowEmpty(row)) continue;

            String responseCode = getCellValue(row.getCell(responseCol));
            String actionCode = getCellValue(row.getCell(actionCol));

            if (!responseCode.isEmpty() && !actionCode.isEmpty()) {
                map.put(responseCode, actionCode);
            }
        }

        return map;
    }

}
