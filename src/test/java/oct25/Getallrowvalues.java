package oct25;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Getallrowvalues {

	public static void main(String[] args) throws Throwable {
FileInputStream fi=new FileInputStream("/Users/shabbeer/Downloads/myFile (1).xlsx");
XSSFWorkbook wb=new XSSFWorkbook(fi);
XSSFSheet ws=wb.getSheet("emp");
int rw=ws.getLastRowNum();
System.out.println("number of rows:"+rw);
for(int i=1;i<=rw;i++) {
	String fname=ws.getRow(i).getCell(0).getStringCellValue();
	String mname=ws.getRow(i).getCell(1).getStringCellValue();
	String lname=ws.getRow(i).getCell(2).getStringCellValue();
	int eid=(int)ws.getRow(i).getCell(3).getNumericCellValue();
	System.out.println(fname+"  "+mname+"  "+ lname+"   "+eid);


	}
fi.close();
wb.close();

}
}