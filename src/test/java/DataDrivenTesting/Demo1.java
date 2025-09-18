package DataDrivenTesting;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class Demo1 {
	public static void main(String[] args) throws IOException {
		FileInputStream f=new FileInputStream("../Basic_Selenium/data.properties");
		Properties p=new Properties();
		p.load(f);
		String str=p.getProperty("email");
		String str1=p.getProperty("password");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
        driver.findElement(By.id("email")).sendKeys(str);
        driver.findElement(By.id("pass")).sendKeys(str1);
	}
}
