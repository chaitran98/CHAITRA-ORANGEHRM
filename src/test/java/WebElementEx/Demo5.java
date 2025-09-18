package WebElementEx;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
public class Demo5 {
	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.facebook.com/");
        Dimension val = driver.findElement(By.id("email")).getSize();
        System.out.println(val);
        System.out.println(val.getHeight());
        System.out.println(val.getWidth());
	}

}
