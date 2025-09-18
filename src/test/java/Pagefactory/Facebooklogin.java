package Pagefactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Facebooklogin {
@FindBy(id="email")
private WebElement username;
@FindBy(id="pass")
private WebElement password;
@FindBy(name="login")
private WebElement loginbutton;
public Facebooklogin(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
public void enterUsername(String name) {
	username.sendKeys(name);
}
public void enterPassword(String pwd) {
	password.sendKeys(pwd);
}
public void clickOnLoginButton() {
	loginbutton.click();
}	
	
}


