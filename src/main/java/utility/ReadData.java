package utility;

import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.IOException;

public class ReadData 
{
 public static String readPropertyFile(String value) throws IOException 
 {
	 Properties prop=new Properties();
	 FileInputStream file=new FileInputStream("C:\\Users\\suraj singh\\eclipse-workspace\\May2025BatchMavenProject\\src\\main\\java\\config\\config.properties");
	 prop.load(file);
	 return prop.getProperty(value);
	 }
 public static String readExcel(int rownum,int colnum) throws EncryptedDocumentException, IOException 
 {
	 FileInputStream file=new FileInputStream("C:\\Users\\suraj singh\\eclipse-workspace\\May2025BatchMavenProject\\ExcelData\\ExcelData.xlsx\\");
	 Sheet es = WorkbookFactory.create(file).getSheet("Sheet1");
	 String value = es.getRow(rownum).getCell(colnum).getStringCellValue();
	return value;
	 
 }
}
