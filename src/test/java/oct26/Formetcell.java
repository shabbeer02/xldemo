package oct26;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.eventusermodel.XSSFSheetXMLHandler;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Formetcell {

	public static void main(String[] args)throws Throwable {
		FileInputStream fi=new FileInputStream("/Users/shabbeer/Downloads/myFile (1).xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(fi);
		XSSFSheet ws=wb.getSheet("emp");
		int rc=ws.getLastRowNum();
		System.out.println("number of sheets"+rc);
		for(int i =1;i<=rc;i++) {
			ws.getRow(i).createCell(4).setCellValue("pass");
			XSSFCellStyle style=wb.createCellStyle();
			XSSFFont font=wb.createFont();
			font.setBold(true);
			style.setFont(font);
			style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			ws.getRow(i).getCell(4).setCellStyle(style);
			
		}
		FileOutputStream fo=new FileOutputStream("/Users/shabbeer/Downloads/result2.xlsx");
		wb.write(fo);
		fo.close();
		wb.close();

	}

}
