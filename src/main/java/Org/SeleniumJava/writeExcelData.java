package Org.SeleniumJava;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class writeExcelData {

    private static String filePath = "..\\SeleniumJava\\src\\main\\resources\\";

    public static void writeToFile(String columnName, String sheetName, String fileName, List<String> customerNames) {

        System.out.println(filePath);
        try (FileInputStream fis = new FileInputStream(new File(filePath + fileName + ".xlsx"))) {

            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            XSSFSheet sheet = workbook.getSheet(sheetName);

            // Step 1: Read the header row to find the correct column index
            Row headerRow = sheet.getRow(0);
            int columnIndex = -1;

            for (int i = 0; i < headerRow.getLastCellNum(); i++) {
                Cell cell = headerRow.getCell(i);
                if (cell != null && cell.getStringCellValue().trim().equalsIgnoreCase(columnName)) {
                    columnIndex = i;
                    break;
                }
            }
            System.out.println("CustomerNames Size :"+customerNames.size());
            // Step 2: Check if column was found
            if (columnIndex == -1) {
                System.out.println("Column '" + columnName + "' not found.");
            } else {
                // Step 3: Print values from that column, starting from row 1 (excluding header)
                for (int j = 1; j <= customerNames.size(); j++) {
                    Row row = sheet.getRow(j);
                    if (row == null) row = sheet.createRow(j);
                    Cell cell=row.getCell(columnIndex);
                    if (cell == null) cell = row.createCell(columnIndex);
                    cell.setCellValue(customerNames.get(j-1));
                  
                }
            }

            try (FileOutputStream fos = new FileOutputStream(filePath + fileName + ".xlsx")) {
                workbook.write(fos);
                fos.flush();  // Ensure data is flushed
                System.out.println("Data written successfully.");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        String[] customerNames={"Lisa Adams","James Canada","Webgility AMC","Aaron Finch"};
        List<String> names=Arrays.asList(customerNames);   
        System.out.println(names);
        writeToFile("customerName", "unpaid", "testData",names);
    }

}
