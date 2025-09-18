package Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
public class Demo2 {
	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.google.co.in/");
		By name = By.tagName("textarea");
		WebElement element = driver.findElement(name);
		element.sendKeys("SEARCH");
	}
}
