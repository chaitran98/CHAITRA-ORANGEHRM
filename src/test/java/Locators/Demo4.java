package Locators;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
public class Demo4 {
	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.flipkart.com/");
		By ob = By.className("Pke_EE");
		WebElement ele = driver.findElement(ob);
		ele.sendKeys("Mobiles");
		By ob1 = By.tagName("svg");
		WebElement ele1 = driver.findElement(ob1);
		ele1.click();
	}
}
