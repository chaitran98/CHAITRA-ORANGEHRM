package Basic;
import org.openqa.selenium.chrome.ChromeDriver;
public class Script4 {
	public static void main(String[] args) {
		ChromeDriver chrome=new ChromeDriver();
		chrome.get("https://www.facebook.com/");
		String title=chrome.getTitle();
		if(title.contains("Facebook")) {
			System.out.println("Facebook page displayed");
		}
		else
			System.out.println("Facebook page not displayed");
	}
}
