package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class facebookloginTest {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		Facebooklogin fb=new Facebooklogin(driver);
		fb.enterUsername("admin");
		fb.enterPassword("abc");
        fb.clickOnLoginButton();
	}

}
