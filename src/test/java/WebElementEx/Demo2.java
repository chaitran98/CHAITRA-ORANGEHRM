package WebElementEx;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Demo2 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.linkText("Create new account")).sendKeys(Keys.ENTER);
		WebElement element = driver.findElement(By.xpath("(//input[@name='sex'])[1]"));
		element.click();
		boolean val=element.isSelected();
		if(val) {
			System.out.println("Male Button selected");
		}else {
			System.out.println("Not selected");
		}
		WebElement element1 = driver.findElement(By.xpath("(//input[@name='sex'])[2]"));
		element1.click();
		boolean val1=element.isSelected();
		if(val1) {
			System.out.println("Male Button selected");
		}else {
			System.out.println("Not selected");
		}
		
		boolean val2=element1.isSelected();
		if(val2) {
			System.out.println("female Button selected");
		}else {
			System.out.println(" Not selected");
		}
	}
}
