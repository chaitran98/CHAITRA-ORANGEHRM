package Listbox;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class Demo {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//a[contains(@id,'u_0_0')]")).click();
		WebElement day=driver.findElement(By.id("day"));
		Select s=new Select(day);
		s.selectByIndex(5);
		WebElement month=driver.findElement(By.id("month"));
		Select s1=new Select(month);
		s1.selectByVisibleText("May");
		WebElement year=driver.findElement(By.id("year"));
		Select s2=new Select(year);
		s2.selectByValue("2010");
		
	}

}
