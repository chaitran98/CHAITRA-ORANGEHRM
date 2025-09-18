package DataDrivenTesting;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class Demo5 {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		 WebDriver driver = new ChromeDriver(); 
	      driver.get("https://www.facebook.com/"); 
		Workbook book=WorkbookFactory.create(new FileInputStream("C:/Users/Chaitra/Desktop/Data.xlsx"));
		    Row tgt_row = book.getSheet("Sheet3").getRow(1); 
		    String un = tgt_row.getCell(0).toString(); 
		    String pwd = tgt_row.getCell(1).toString(); 
		    //enter username 
		    driver.findElement(By.id("email")).sendKeys(un); 
		    driver.findElement(By.id("pass")).sendKeys(pwd); 
		    driver.findElement(By.id("loginButton")).click();
		
		
	}

}
