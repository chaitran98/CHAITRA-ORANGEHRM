package Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
public class Demo9 {
	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.amazon.in/");
        WebElement ele=driver.findElement(By.cssSelector("input[id='nav-link-accountList-nav-line-1']"));
        ele.click();
        
	}

}
