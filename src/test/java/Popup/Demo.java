package Popup;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Demo {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.abhibus.com/");
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Login/SignUp")).click();
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//span[text()='Sign in with google']")).click();
		driver.findElement(By.id("login-google-link")).click();
		//driver.findElement(By.partialLinkText("Sign in with google")).click();
		
	}
}
