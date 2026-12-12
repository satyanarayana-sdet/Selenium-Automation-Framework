
package Utils;

import java.io.FileInputStream;

import java.io.IOException;

import org.apache.poi.ss.usermodel.*;

public class ExcelUtils {

    public static Object[][] getExcelData(
            String filePath, String sheetName) {

        Object[][] data;

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new RuntimeException(
                    "Sheet not found: " + sheetName);
            }

            int rows = sheet.getLastRowNum();
            int cols = sheet.getRow(0).getLastCellNum();

            data = new Object[rows][cols];

            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i <= rows; i++) {

                Row row = sheet.getRow(i);

                for (int j = 0; j < cols; j++) {

                    Cell cell = row == null ? null :
                        row.getCell(j);

                    data[i - 1][j] = cell == null ?
                        "" : formatter.formatCellValue(cell);
                }
            }

        } catch (IOException e) {

            throw new RuntimeException(
                "Unable to read Excel file", e);
        }

        return data;
    }
}
