package WebElementEx;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
public class Demo3 {
	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.amazon.in/");
		WebElement ele = driver.findElement(By.id("nav-logo-sprites"));
		boolean val = ele.isDisplayed();
        if(val) {
        	System.out.println("Logo is displayed");
        }
        else
        	System.out.println("Logo not displayed");
	}
}
