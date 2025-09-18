package Popup;
import java.util.Iterator;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class Demo2 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.yatra.com/");
		driver.manage().window().maximize();
		driver.findElement(By.className("css-9ehau2")).click();
		driver.findElement(By.xpath("//p[contains(text(),'Login or Create Account')]")).click();
		driver.findElement(By.id("fb-login-btn")).click();
		Set<String> s = driver.getWindowHandles();
		Iterator<String> itr=s.iterator();
		while(itr.hasNext()) {
			String refid=itr.next();
			driver.switchTo().window(refid);
		}
		driver.findElement(By.xpath("//a[contains(text(),'Create New Account')]")).click();
		driver.quit();
	}

}
