package WebElementEx;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
public class Demo9 {
	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.google.com/");
		 List<WebElement> ele = driver.findElements(By.tagName("a"));
         for (int i = 0; i < ele.size(); i++) {
	            WebElement text = ele.get(i);
	            System.out.println(text.getText());
		 }
		System.out.println(ele.size());
	}

}
