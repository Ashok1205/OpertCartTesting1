package utilis;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelUtilities {
    public FileInputStream fileInputStream ;
     public FileOutputStream fileOutputStream ;
     public XSSFWorkbook workbook ;
     public XSSFSheet sheet ;
     public XSSFRow xssfRow ;
     public XSSFCell xssfCell ;
String path ;

     public ExcelUtilities (String path){
this.path = path ;
     }
   public int getRowCount (String sheetName) throws IOException {
         fileInputStream = new FileInputStream(path);
         workbook = new XSSFWorkbook(fileInputStream);
         sheet = workbook.getSheet(sheetName);
         int rowCount = sheet.getLastRowNum();
         workbook.close();
         fileInputStream.close();

         return rowCount ;
   }

   public int getCellCount (String sheetName, int rowNo)throws IOException {
       fileInputStream = new FileInputStream(path);
       workbook = new XSSFWorkbook(fileInputStream);
       sheet = workbook.getSheet(sheetName);
xssfRow = sheet.getRow(rowNo);
int cellCount = xssfRow.getLastCellNum();
workbook.close();
       fileInputStream.close();
       return cellCount ;
   }

   public String getCellData (String sheetName , int rowNo , int columnNo)throws IOException {
       fileInputStream = new FileInputStream(path);
       workbook = new XSSFWorkbook(fileInputStream);
       sheet = workbook.getSheet(sheetName);
       xssfRow = sheet.getRow(rowNo);
       xssfCell = xssfRow.getCell(columnNo) ;

       DataFormatter dataFormatter = new DataFormatter();
       String data ;
       try {
           data = dataFormatter.formatCellValue(xssfCell);
       } catch (Exception e) {
           data = "" ;
       }
       workbook.close();
       fileInputStream.close();
       return data ;
   }
}
