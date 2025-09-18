package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo3 {
	@Test(priority=0)
public void a1() {
	//System.out.println("Hello");
	Reporter.log("Hello",true);
}
	@Test(invocationCount=3)
public void c1() {
		System.out.println("Morning");
	}
	@Test
public void b1() {
		System.out.println("Good");
	}
}
