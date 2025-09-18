package WebElementEx;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
public class Demo8 {
	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.flipkart.com/");
		WebElement ele = driver.findElement(By.className("Pke_EE"));
		String att = ele.getAttribute("placeholder");
		System.out.println(att);
		if(att==null) {
			System.out.println("Default value not present");
		}
		else
			System.out.println("Default value present");
	}

}
