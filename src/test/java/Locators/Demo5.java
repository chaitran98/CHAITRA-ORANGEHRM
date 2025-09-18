package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Demo5 {
	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.amazon.in/");
		By value = By.id("nav-link-accountList-nav-line-1");
        WebElement element = driver.findElement(value);
        element.click();
        
        By value1 = By.id("ab-registration-ingress-link");
        WebElement element1 = driver.findElement(value1);
        element1.click();
        
        By value2 = By.id("businessEmail-field-id");
        WebElement element2 = driver.findElement(value2);
        element2.sendKeys("chaitra");
        
        By value3 = By.id("submit-email");
        WebElement element3 = driver.findElement(value3);
        element3.click();
        
        driver.close();
	}
	
}
