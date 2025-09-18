package Basic;
import org.openqa.selenium.chrome.ChromeDriver;
public class Script5 {
	public static void main(String[] args) {
		ChromeDriver chrome=new ChromeDriver();
		chrome.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		String title=chrome.getTitle();
		if(title.equals("OrangeHRM")) {
			System.out.println("orangehrm page is opened");
		}
		else
			System.out.println("orangehrm page is not opened");
	chrome.close();
}
}
