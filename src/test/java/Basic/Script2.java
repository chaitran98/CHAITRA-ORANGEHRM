package Basic;

import org.openqa.selenium.chrome.ChromeDriver;

public class Script2 {

	public static void main(String[] args) {
		ChromeDriver chrome=new ChromeDriver();
		chrome.get("https://www.facebook.com/");
		ChromeDriver chrome1=new ChromeDriver();
		chrome1.get("https://www.google.com/");
		chrome1.close();
		chrome.close();

	}

}
