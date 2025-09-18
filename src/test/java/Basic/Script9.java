package Basic;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class Script9 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.navigate().to("https://www.facebook.com/");
		driver.navigate().back();
		String title=driver.getTitle();
		if(title.contains("Google"))
		System.out.println("Google webpage displayed");
		else {
			System.out.println("Google webpage not displayed");
		}
		driver.manage().window().setSize(new Dimension (400,500));
		driver.manage().window().setPosition(new Point(300,450));
		driver.manage().window().maximize();
		driver.navigate().forward();
		String title1=driver.getTitle();
		if(title1.contains("Facebook"))
			System.out.println("Facebook webpage displayed");
			else {
				System.out.println("Facebook webpage not displayed");
			}
		driver.navigate().refresh();
		driver.close();
		
	}

}
