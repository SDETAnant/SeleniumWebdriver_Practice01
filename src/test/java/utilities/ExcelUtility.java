package utilities;

import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

//This utility class is used to read data from Excel files
//Commonly used in automation frameworks for data-driven testing
public class ExcelUtility {

 // FileInputStream is used to read the Excel file from the system
 public static FileInputStream inputStream;

 // XSSFWorkbook represents the complete Excel workbook (.xlsx file)
 public static XSSFWorkbook workbook;

 // XSSFSheet represents a single sheet inside the workbook
 public static XSSFSheet excelsheet;

 // XSSFRow represents a single row in the Excel sheet
 public static XSSFRow row;

 // XSSFCell represents a single cell in a row
 public static XSSFCell cell;

 // This method reads a particular cell value from Excel
 // Parameters:
 // fileName  -> Excel file path
 // sheetName -> Sheet name inside Excel
 // rowNo     -> Row number
 // cellNo    -> Cell number
 public static String getCellvalue(String fileName, String sheetName, int rowNo, int cellNo) {

     try {
         // Open the Excel file in read mode
         inputStream = new FileInputStream(fileName);

         // Load the Excel file into the workbook
         workbook = new XSSFWorkbook(inputStream);

         // Access the required sheet by its name
         excelsheet = workbook.getSheet(sheetName);

         // Get the required cell value using row and cell number
         // toString() converts cell data into String format
         String cell = excelsheet.getRow(rowNo).getCell(cellNo).toString();

         // Close the workbook to release memory
         workbook.close();

         // Return the extracted cell value
         return cell;

     } catch (Exception e) {
         // If any exception occurs (file not found, null value, etc.)
         // return empty string to avoid test failure
         return "";
     }
 }

 // This method returns total number of rows present in a sheet
 public static int getRowCount(String fileName, String sheetName) {

     try {
         // Open Excel file
         inputStream = new FileInputStream(fileName);

         // Load workbook
         workbook = new XSSFWorkbook(inputStream);

         // Access the required sheet
         excelsheet = workbook.getSheet(sheetName);

         // getLastRowNum() returns index (starts from 0)
         // So we add +1 to get actual row count
         int totalRows = excelsheet.getLastRowNum() + 1;

         // Close workbook
         workbook.close();

         // Return total row count
         return totalRows;

     } catch (Exception e) {
         // Return 0 if any issue occurs
         return 0;
     }
 }

 // This method returns total number of columns present in the first row
 public static int getColCount(String fileName, String sheetName) {

     try {
         // Open Excel file
         inputStream = new FileInputStream(fileName);

         // Load workbook
         workbook = new XSSFWorkbook(inputStream);

         // Access the required sheet
         excelsheet = workbook.getSheet(sheetName);

         // getLastCellNum() gives total number of cells in a row
         int totalCol = excelsheet.getRow(0).getLastCellNum();

         // Close workbook
         workbook.close();

         // Return total column count
         return totalCol;

     } catch (Exception e) {
         // Return 0 if any issue occurs
         return 0;
     }
 }
}

