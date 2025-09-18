package Popup;
import java.awt.AWTException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class Demo3 {
	public static void main(String[] args) throws AWTException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		WebElement val = driver.findElement(By.id("email"));
		val.sendKeys("abc");
		val.sendKeys(Keys.CONTROL+"a");
		val.sendKeys(Keys.CONTROL+"c");
		val.sendKeys(Keys.TAB,Keys.CONTROL+"v");
		
	}

}
