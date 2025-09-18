package DataDrivenTesting;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
public class Demo2 {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//String path="../Basic_Selenium/Data.xlsx";
		String path = "C:/Users/Chaitra/Desktop/Data.xlsx";
		FileInputStream file=new FileInputStream(path);
		Workbook book=WorkbookFactory.create(file);
		Sheet s=book.getSheet("Sheet1");
		Row r=s.getRow(0);
		Cell c=r.getCell(0);
		String data = c.getStringCellValue();
		System.out.println(data);
	}

}
