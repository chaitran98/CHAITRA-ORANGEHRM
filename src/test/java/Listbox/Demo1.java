package Listbox;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class Demo1 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//a[contains(@id,'u_0_0')]")).click();
		WebElement day=driver.findElement(By.id("day"));
		Select s=new Select(day);
		boolean val = s.isMultiple();
		if(val) {
			System.out.println("It is multiselectable");
		}
		else
			System.out.println("It is not multiselectable");
	}

}
