package WebElementEx;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
public class Demo7 {
	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.facebook.com/");
		 WebElement val = driver.findElement(By.id("email"));
		 val.sendKeys("abc");
		 String value1=val.getAttribute("value");
		 System.out.println(value1);
		 
		 
	}

}
