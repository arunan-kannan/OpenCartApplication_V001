package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	
	public static FileInputStream fi;
	public static FileOutputStream fo;
	public static XSSFWorkbook wb;
	public static XSSFSheet ws;
	public static XSSFRow row;
	public static XSSFCell cell;
	public static CellStyle style;
	
	String excelFilePath;
	public ExcelUtility(String excelFilePath)
	{
		this.excelFilePath = excelFilePath;
	}
	
	public int getRowCount(String xlSheet) throws IOException
	{
		fi = new FileInputStream(excelFilePath);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(xlSheet);
		int rowCount = ws.getLastRowNum(); //we can also use getPhysicalNumerOfRows() method
		wb.close();
		fi.close();
		return rowCount;
		
	}
	
	public int getCellCount(String xlSheet, int rowNumber) throws IOException
	{
		fi = new FileInputStream(excelFilePath);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(xlSheet);
		row = ws.getRow(rowNumber);
		int cellCount = row.getLastCellNum(); //we can also use getPhysicalNumberOfCells() method
		wb.close();
		fi.close();
		return cellCount;
 		
	}
	
	public String getCellData(String xlSheet, int rowNumber, int cellNumber) throws IOException
	{
		fi = new FileInputStream(excelFilePath);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(xlSheet);
		row = ws.getRow(rowNumber);
		cell = row.getCell(cellNumber);
		
		String cellData;
		try
		{
			//cellData = cell.toString(); // line-60 and line-62 do the same operation
			DataFormatter formatData = new DataFormatter();
			cellData = formatData.formatCellValue(cell); //it will convert the cell data into string regardless of datatype
			
		}
		catch(Exception e)
		{
			cellData = "";
		}
        wb.close();
        fi.close();
        return cellData;
	}
	
	public void setCellData(String xlSheet, int rowNumber, int cellNumber, String setData) throws IOException
	{
		File excelFile = new File(excelFilePath);
		if(!excelFile.exists()) // creates new file if its not exists
		{
			wb = new XSSFWorkbook(fi);
			fo = new FileOutputStream(excelFilePath);
			wb.write(fo);
		}
		fi = new FileInputStream(excelFilePath);
		wb = new XSSFWorkbook(fi);
		if(wb.getSheetIndex(xlSheet)==-1) // creates the sheet if its not exist
		{
			wb.createSheet(xlSheet);
		}
		ws = wb.getSheet(xlSheet);
		if(ws.getRow(rowNumber)==null) // creates new row if its not exists
		{
			ws.createRow(rowNumber);
		}
		row = ws.getRow(rowNumber);
		cell = row.createCell(cellNumber);
		cell.setCellValue(setData);
		fo = new FileOutputStream(excelFilePath);
		wb.write(fo);
		wb.close();
		fi.close();
	}
	
	public void fillGreenColor(String xlSheet, int rowNumber, int cellNumber) throws IOException
	{
		fi = new FileInputStream(excelFilePath);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(xlSheet);
		row = ws.getRow(rowNumber);
		cell = row.getCell(cellNumber);
		
		style = wb.createCellStyle();
		style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		cell.setCellStyle(style);
		
		fo = new FileOutputStream(excelFilePath);
		wb.write(fo);
		wb.close();
		fi.close();
	}
	
	public void fillRedColor(String xlSheet, int rowNumber, int cellNumber) throws IOException
	{
		fi = new FileInputStream(excelFilePath);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(xlSheet);
		row = ws.getRow(rowNumber);
		cell = row.getCell(cellNumber);
		
		style = wb.createCellStyle();
		style.setFillForegroundColor(IndexedColors.RED.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		cell.setCellStyle(style);
		
		fo = new FileOutputStream(excelFilePath);
		wb.write(fo);
		wb.close();
		fi.close();
	}
	
		
}
