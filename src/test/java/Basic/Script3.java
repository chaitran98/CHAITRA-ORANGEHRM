package Basic;
import org.openqa.selenium.chrome.ChromeDriver;
public class Script3 {
	public static void main(String[] args) {
		ChromeDriver chrome=new ChromeDriver();
		chrome.get("https://www.amazon.in/");
		String title=chrome.getTitle();
		System.out.println("Title is " +title);
        String url=chrome.getCurrentUrl();
        System.out.println("URL is " +url);
        chrome.close();
	}
}
