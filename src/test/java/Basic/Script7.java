package Basic;

import org.openqa.selenium.chrome.ChromeDriver;

public class Script7 {

	public static void main(String[] args) {
		ChromeDriver chrome=new ChromeDriver();
		chrome.get("https://www.facebook.com/");
		chrome.get("https://www.google.com/");
		String title=chrome.getTitle();
		System.out.println(title);
		String url=chrome.getCurrentUrl();
		System.out.println(url);
        if(title.contains("Facebook")) {
        	System.out.println("Correrct page displayed");
        }
        else
        	System.out.println("Incorrect page displayed");
	}

}
