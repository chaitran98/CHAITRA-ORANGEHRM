package Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
public class Demo16 {
	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.amazon.in/");
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("Oneplus");
        driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
        //span[contains(text(),'OnePlus 13R')] can use contains
        String val=driver.findElement(By.xpath("//span[text()='OnePlus 13R | Smarter with OnePlus AI (12GB RAM, 256GB Storage Nebula Noir)']/../../../..//span[@class='a-price-whole']")).getText();
        System.out.println(val);
	}

}
