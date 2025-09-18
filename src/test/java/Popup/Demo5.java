package Popup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class Demo5 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.yatra.com/");
		driver.findElement(By.xpath("//div[@class='css-w7k25o']")).click();
        driver.findElement(By.xpath("//span[text()='June 2025']/../../../..//div[@class='react-datepicker__day react-datepicker__day--012']")).click();
	}
}
