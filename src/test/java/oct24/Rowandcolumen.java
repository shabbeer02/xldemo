package oct24;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Rowandcolumen {

	public static void main(String[] args) throws Throwable {
	FileInputStream fi= new FileInputStream("/Users/shabbeer/Downloads/myFile (1).xlsx");
 XSSFWorkbook wb=new XSSFWorkbook(fi);
 XSSFSheet ws=wb.getSheet("emp");
 XSSFRow row=ws.getRow(0);
 int rc=ws.getLastRowNum();
 int cc=row.getLastCellNum();
 System.out.println( "number of rows::"  +rc);
 System.out.println("number of cells::" +cc);
 fi.close();
 wb.close();
 
	 
 }
	 
	 
}

