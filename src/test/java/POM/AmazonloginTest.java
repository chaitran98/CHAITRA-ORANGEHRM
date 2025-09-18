package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonloginTest {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Amazonlogin al=new Amazonlogin(driver);
		al.clickOnLogin();
		al.clickOnBusiness();
		al.enterEmail("chaitra");
		al.clickOnGetstarted();
	}

}
