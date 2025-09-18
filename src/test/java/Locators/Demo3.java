package Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
public class Demo3 {
	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.amazon.in/");
		By ob = By.id("twotabsearchtextbox");
		WebElement ele = driver.findElement(ob);
		ele.sendKeys("Iphone");
		By ob1 = By.id("nav-search-submit-button"); 
		WebElement ele2 = driver.findElement(ob1); 
		ele2.click(); 
	}
}
