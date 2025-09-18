package Pagefactory;
import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Webelementex {
	@FindBy(tagName="a")
	private List<WebElement> link ;
	public Webelementex(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public void getLinkText() {
		for(int i=0;i<link.size();i++) {
			System.out.println(link.get(i).getText());
		}  
	}
}
