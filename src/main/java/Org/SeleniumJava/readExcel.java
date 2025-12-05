package Org.SeleniumJava;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class readExcel {

	private static String filePath = "..\\SeleniumJava\\src\\main\\resources\\";

	public static List<String> getSpecificColumnData(String columnName, String sheetName, String fileName) {
	    List<String> data = new ArrayList<>();
	    try (FileInputStream fis = new FileInputStream(new File(filePath + fileName + ".xlsx"));
	         XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

	        XSSFSheet sheet = workbook.getSheet(sheetName);
	        if (sheet == null) {
	            throw new RuntimeException("Sheet '" + sheetName + "' not found.");
	        }

	        int headerRowIndex = 0;
	        Row headerRow = sheet.getRow(headerRowIndex);
	        if (headerRow == null) {
	            throw new RuntimeException("Header row not found in sheet.");
	        }

	        int columnIndex = -1;
	        for (Cell cell : headerRow) {
	            if (cell.getStringCellValue().trim().equalsIgnoreCase(columnName)) {
	                columnIndex = cell.getColumnIndex();
	                break;
	            }
	        }

	        if (columnIndex == -1) {
	            throw new RuntimeException("Column '" + columnName + "' not found in sheet.");
	        }

	        // Loop through remaining rows and collect data
	        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
	            Row row = sheet.getRow(i);
	            if (row != null && row.getCell(columnIndex) != null) {
	                data.add(row.getCell(columnIndex).toString().trim());
	            }
	        }

	    } catch (Exception e) {
	        System.out.println("Error reading Excel file: " + e.getMessage());
	        e.printStackTrace();
	    }
	    return data;
	}


	public static void main(String[] args) {
		System.out.println(getSpecificColumnData("customerName", "partiallypaid", "testData"));
	}
}