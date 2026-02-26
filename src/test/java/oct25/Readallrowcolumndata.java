package oct25;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Readallrowcolumndata {

	public static void main(String[] args) throws Throwable {
		FileInputStream fi=new FileInputStream("/Users/shabbeer/Downloads/myFile (1).xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(fi);
		XSSFSheet ws=wb.getSheet("emp");
		int rc=ws.getLastRowNum();
		System.out.println("no of rows"+rc);
		String fname =ws.getRow(1).getCell(0).getStringCellValue();
		String mname=ws.getRow(2).getCell(1).getStringCellValue();
		String lname=ws.getRow(3).getCell(2).getStringCellValue();
		int eid=(int)ws.getRow(4).getCell(3).getNumericCellValue();
		System.out.println( fname+"  "+mname+"  "+ lname+"  "+eid);
		fi.close();
		wb.close();
	}

}
