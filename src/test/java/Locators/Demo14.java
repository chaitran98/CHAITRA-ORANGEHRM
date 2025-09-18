package Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
public class Demo14 {
	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.amazon.in/");
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("Apple iPhone 15 (128 GB) - Pink");
        driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		String val=driver.findElement(By.xpath("//span[text()='Apple iPhone 15 (128 GB) - Pink']/../../../..//span[@class='a-price']")).getText();
	    System.out.println(val);
	}
}
