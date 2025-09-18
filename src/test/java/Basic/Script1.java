package Basic;
import org.openqa.selenium.chrome.ChromeDriver;
public class Script1 {
	public static void main(String[] args) {
		ChromeDriver chrome=new ChromeDriver();
		chrome.get("https://www.facebook.com/");
		//chrome.get("https://www.google.com/");
		chrome.close();
	}
}
