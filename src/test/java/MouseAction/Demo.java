package MouseAction;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
public class Demo {
	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.irctc.co.in/nget/train-search");
		Actions a=new Actions(driver);
		WebElement ele = driver.findElement(By.linkText("MORE"));
		a.moveToElement(ele).perform();
		driver.findElement(By.linkText("Link Your Aadhaar")).click();
		
	}

}
