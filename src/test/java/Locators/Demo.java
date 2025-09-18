package Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Demo {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		//username
		By un = By.tagName("email");
		WebElement element = driver.findElement(un);
		element.sendKeys("cha");
		//password
		By pwd = By.tagName("passContainer");
		WebElement element1 = driver.findElement(pwd);
		element1.sendKeys("hjuyt8776");
	}
}
