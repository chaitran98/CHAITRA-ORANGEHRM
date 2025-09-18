package Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
public class Demo13 {
	public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new EdgeDriver();
	driver.get("https://www.flipkart.com/");
	driver.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys("REDMI 9 Activ (Coral Green, 128 GB)");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//button[@class='_2iLD__']")).click();
	String val=driver.findElement(By.xpath("//div[@class='KzDlHZ']/../..//div[@class='hl05eU']")).getText();
    System.out.println(val);
	}
}
