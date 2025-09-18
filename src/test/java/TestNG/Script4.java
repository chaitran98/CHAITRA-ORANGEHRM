package TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Script4 {
	@Test
	public void Signup() {
		Assert.fail();
		System.out.println("Signup method executed");
	}
	@Test(dependsOnMethods="Signup",alwaysRun=true)
	public void login() {
		
		System.out.println("login method executed");
	}
}
