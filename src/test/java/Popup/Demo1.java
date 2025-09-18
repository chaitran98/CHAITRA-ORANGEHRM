package Popup;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class Demo1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
		Alert alert=driver.switchTo().alert();
		System.out.println(alert.getText());
		alert.accept();
		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
		Alert alert1=driver.switchTo().alert();
		alert1.dismiss();
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
		Alert alert2=driver.switchTo().alert();
		alert2.sendKeys("accept");
		Thread.sleep(1000);
		alert2.accept();  
	}
}
