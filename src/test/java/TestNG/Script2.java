package TestNG;

import org.testng.annotations.Test;

public class Script2 {
	@Test
	public void CreateAccount(){
		System.out.println("Create account");
	}
	@Test(dependsOnMethods="CreateAccount")
	public void Signup(){
		System.out.println("signup");
	}
}
