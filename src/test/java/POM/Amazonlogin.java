package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Amazonlogin {
private WebElement login;
private WebElement business;
private WebElement email;
private WebElement getstarted;
public Amazonlogin(WebDriver driver) {
	login=driver.findElement(By.id("nav-link-accountList-nav-line-1"));
	business=driver.findElement(By.id("ab-registration-ingress-link"));
	email=driver.findElement(By.id("businessEmail-field-id"));
	getstarted=driver.findElement(By.id("submit-email"));
}
public void clickOnLogin() {
	login.click();
}	
public void clickOnBusiness() {
	business.click();
	}
public void enterEmail(String name) {
	email.sendKeys(name);
}
public void clickOnGetstarted() {
	getstarted.click();
	}
}
