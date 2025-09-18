package WebElementEx;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
public class Demo6 {
	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.facebook.com/");
		Dimension val = driver.findElement(By.id("email")).getSize();
		Dimension val1 = driver.findElement(By.id("pass")).getSize();
		System.out.println(val);
		System.out.println(val1);
		if(val.equals(val1)) {
			System.out.println("Both are equal");
		}
		else {
			System.out.println("Both are not equal");
		}

	}

}
