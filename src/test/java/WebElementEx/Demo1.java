package WebElementEx;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Demo1 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.linkText("Create new account")).sendKeys(Keys.ENTER);
		WebElement val = driver.findElement(By.name("firstname"));
		val.sendKeys("chai");
		val.sendKeys(Keys.CONTROL+"a");
		val.sendKeys(Keys.BACK_SPACE);
	}

}
