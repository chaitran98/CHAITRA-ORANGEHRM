package Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
public class Demo1 {
	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.facebook.com/");
		//find elemets using id(), username
		 By ab = By.id("email");
         WebElement element = driver.findElement(ab);
         element.sendKeys("chaitra");
         //pwd
         By ab1 = By.id("pass");
         WebElement element1 = driver.findElement(ab1);
         element1.sendKeys("chaitra");
	}

}
