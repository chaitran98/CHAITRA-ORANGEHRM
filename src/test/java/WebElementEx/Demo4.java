package WebElementEx;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
public class Demo4 {
	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.amazon.in/");
        boolean val = driver.findElement(By.id("twotabsearchtextbox")).isEnabled();
        if(val) {
        	System.out.println("Search field enabled");
        }
        else
        	System.out.println("Not enabled");
	}

}
