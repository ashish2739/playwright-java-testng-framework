package com.automation.utils;

import org.apache.poi.ss.usermodel.*;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelReader {

    // Returns every row (except the header) as an array of text values
    public static List<String[]> read(String file, String sheetName) throws Exception {
        InputStream is = ExcelReader.class.getClassLoader().getResourceAsStream(file);
        Workbook workbook = WorkbookFactory.create(is);
        Sheet sheet = workbook.getSheet(sheetName);
        DataFormatter formatter = new DataFormatter();

        int columns = sheet.getRow(0).getLastCellNum();      // number of header columns
        List<String[]> rows = new ArrayList<>();

        for (int r = 1; r <= sheet.getLastRowNum(); r++) {   // start at 1 to skip headers
            Row row = sheet.getRow(r);
            if (row == null) continue;                       // skip blank rows
            String[] values = new String[columns];
            for (int c = 0; c < columns; c++) {
                values[c] = formatter.formatCellValue(row.getCell(c));   // empty cell -> ""
            }
            rows.add(values);
        }
        workbook.close();
        return rows;
    }
}
