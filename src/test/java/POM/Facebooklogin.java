package POM;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Facebooklogin {
private WebElement username;
private WebElement password;
private WebElement loginbutton;
public Facebooklogin(WebDriver driver) {
	username=driver.findElement(By.id("email"));
	password=driver.findElement(By.id("pass"));
	loginbutton=driver.findElement(By.name("login"));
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
