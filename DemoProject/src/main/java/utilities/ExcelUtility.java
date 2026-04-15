package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constant.Constant;

public class ExcelUtility {
	static FileInputStream f;  // to read data from the file (JAVA I/O stream class)
	static XSSFWorkbook wb; //XSSFWorkbook: To read data from workbook (part of Apache POI library class)
	static XSSFSheet   sh; //XSSFSheet: To read data from the sheet
	
	public static String getStringData(int a,int b, String sheet) throws IOException//a represents row value and b represents column value
	{
		f=new FileInputStream(Constant.TESTDATAFILE);
		wb= new XSSFWorkbook(f); 
		sh=wb.getSheet(sheet); //getSheet() : method used to get the data from the sheet
		XSSFRow r =sh.getRow(a); //inbuilt class used to read data from the row
		XSSFCell c = r.getCell(b); //apache class used to read data from cell
		return c.getStringCellValue(); //getStringCellValue() : method used to get string data from the cell
	}
	
	public static String getIntegerData(int a, int b, String sheet) throws IOException
	{
		f = new FileInputStream(Constant.TESTDATAFILE);
		wb=new XSSFWorkbook(f);
		sh=wb.getSheet(sheet);
		XSSFRow r=sh.getRow(a);
		XSSFCell c =r.getCell(b);
		//System.out.println("Values are stored in double : " +c.getNumericCellValue()); //To see if all cell values are taken as double or not (Not required)
		int x =(int)c.getNumericCellValue(); //(typecasting) convert double value from the cell , to get double value to int value
		return String.valueOf(x); //used to convert type conversion - one data type to another
	}
	
}
