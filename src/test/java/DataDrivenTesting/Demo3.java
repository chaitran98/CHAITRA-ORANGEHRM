package DataDrivenTesting;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
public class Demo3 {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		        String path="../Basic_Selenium/Data.xlsx";
				FileInputStream file=new FileInputStream(path);
				Workbook book=WorkbookFactory.create(file);
				Sheet s=book.getSheet("Sheet1");
				Row r=s.createRow(1);
				Cell c=r.createCell(0);
				c.setCellValue("Automation");
				FileOutputStream out=new FileOutputStream(path);
				book.write(out);
	}
}
