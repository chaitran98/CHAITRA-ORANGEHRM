package DataDrivenTesting;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
public class Demo4 {
		public static void main(String[] args) throws EncryptedDocumentException, IOException {
	        String path="../Basic_Selenium/Data.xlsx";
			FileInputStream file=new FileInputStream(path);
			Workbook book=WorkbookFactory.create(file);
			Sheet s=book.getSheet("Sheet1");
			int Rcount = s.getLastRowNum();
			for(int i=0;i<=Rcount;i++) {
				        Row Rval = s.getRow(i);
		                int count = Rval.getLastCellNum(); 
		                System.out.println(+count);
			}
	}

}
