package Pagefactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import POM.Facebooklogin;

public class Webelementextest {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		Webelementex webe=new Webelementex(driver);
		webe.getLinkText();
		

	}

}
