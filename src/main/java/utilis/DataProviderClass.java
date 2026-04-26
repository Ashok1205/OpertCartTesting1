package utilis;
import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviderClass {


    @DataProvider(name = "LogInData")
    public String [][]getData() throws IOException {
String path = ".\\testData\\openCartLogInDetails.xlsx" ;
ExcelUtilities excelUtilities = new ExcelUtilities(path);

int totalRows = excelUtilities.getRowCount("Sheet1");
        int totalCols = excelUtilities.getCellCount("Sheet1", totalRows);

String [][] logInData = new String[totalRows][totalCols];

for (int i = 1 ; i<=totalRows ; i++){
    for (int j = 0 ; j<totalCols;j++){
        logInData [i-1][j] = excelUtilities.getCellData("Sheet1", i , j);

    }
}
return logInData ;
    }
}
