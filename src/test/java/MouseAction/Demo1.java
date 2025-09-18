package MouseAction;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class Demo1 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//a[contains(@id,'u_0_0')]")).click();
		Actions a=new Actions(driver);
		WebElement val = driver.findElement(By.xpath("//input[contains(@id,'u_0_8')]"));
		a.keyDown(Keys.SHIFT).perform();
		a.sendKeys(val,"c").perform();
		a.keyUp(Keys.SHIFT).perform();
		a.sendKeys(val,"h").perform();
		a.keyDown(Keys.SHIFT).perform();
		a.sendKeys(val,"a").perform();
		a.keyUp(Keys.SHIFT).perform();
		a.sendKeys(val,"i").perform();
		a.keyDown(Keys.SHIFT).perform();
		a.sendKeys(val,"t").perform();
		a.keyUp(Keys.SHIFT).perform();
		a.sendKeys(val,"r").perform();
		a.keyDown(Keys.SHIFT).perform();
		a.sendKeys(val,"a").perform();
	}
}
