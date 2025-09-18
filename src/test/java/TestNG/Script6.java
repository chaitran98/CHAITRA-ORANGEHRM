package TestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Script6 {
	@BeforeMethod
	public void login() {
		System.out.println("Login to app");
	}
	@Test
	public void Adduser() {
		System.out.println("User added");
	}
	@AfterMethod
	public void logout() {
		System.out.println("Logout to app");
	}

}
