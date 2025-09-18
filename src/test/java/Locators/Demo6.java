package Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
public class Demo6 {
	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.amazon.in/");
        driver.findElement(By.id("nav-link-accountList-nav-line-1")).click();
        driver.findElement(By.id("ab-registration-ingress-link")).click();
        driver.findElement(By.id("businessEmail-field-id")).sendKeys("chaitra");
        driver.findElement(By.id("submit-email")).click();
        driver.close();
	}
}
