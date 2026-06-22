package utility;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataProvider 
{
    XSSFWorkbook wb;

    public ExcelDataProvider()
    {
        try
        {
            File src = new File("C:\\Users\\Nirmalya.Mohanta\\OneDrive - Coforge Limited\\Desktop\\AUTOMATION\\easy.my.trip\\data.xlsx");
            FileInputStream fis = new FileInputStream(src);
            wb = new XSSFWorkbook(fis);
        }
        catch (Exception ex)
        {
            System.out.println("Unable to load Excel file: " + ex.getMessage());
        }
    }

    public String getStringData(String sheetName, int row, int col)
    {
        return wb.getSheet(sheetName).getRow(row).getCell(col).getStringCellValue();
    }

    public double getNumericData(String sheetName, int row, int col)
    {
        return wb.getSheet(sheetName).getRow(row).getCell(col).getNumericCellValue();
    }
}