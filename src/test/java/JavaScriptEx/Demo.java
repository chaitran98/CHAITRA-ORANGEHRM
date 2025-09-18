package JavaScriptEx;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Demo {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("document.getElementById('email').value='admin'");
		js.executeScript("document.getElementById('pass').value='pwd'");
		WebElement loginButton = driver.findElement(By.name("login"));
		js.executeScript("arguments[0].click();", loginButton);
	}
}
