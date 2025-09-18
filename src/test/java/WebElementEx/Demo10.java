//WATS to display all the Images Source Attribute Property Value as an output in flipkart app
package WebElementEx;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
public class Demo10 {
	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.flipkart.com/");
		List<WebElement> ele = driver.findElements(By.tagName("img"));
		for(int i=0;i<ele.size();i++) {
			WebElement value = ele.get(i);
			String out = value.getAttribute("src");
			System.out.println(out);
		
		
		
		
		
		
		
		
		
		
		
		
		/*List<WebElement> images = driver.findElements(By.tagName("img"));
		 for (int i = 0; i < images.size(); i++) {
	             WebElement src = images.get(i);
				String val = src.getAttribute("src");
	            System.out.println(val);*/
	}}

}
