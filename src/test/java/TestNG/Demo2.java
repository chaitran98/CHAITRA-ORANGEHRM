package TestNG;

import org.testng.annotations.Test;

public class Demo2 {
	@Test(invocationCount=4)
	public void addaccount() {
		System.out.println("account added");
	}
}
