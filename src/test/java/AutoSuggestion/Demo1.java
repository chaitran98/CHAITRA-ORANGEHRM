package AutoSuggestion;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
public class Demo1 {
		public static void main(String[] args) throws InterruptedException {
			WebDriver driver=new EdgeDriver();
			driver.get("https://www.google.com/");
			driver.findElement(By.id("APjFqb")).sendKeys("selenium");
			Thread.sleep(2000);
			String value="Selenium testing";
			List<WebElement> val=driver.findElements(By.xpath("//ul[@class='G43f7e']/li"));
	        for (int i = 0; i < val.size(); i++) {
	        	WebElement text = val.get(i);
	        	if (value.equalsIgnoreCase(val.get(i).getText())) {
	                val.get(i).click();  
	                              
	            }
	        	}
	        }  
		}
	


