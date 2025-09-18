package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo {
@Test
public void test() {
	//System.out.println("hello");
	//Reporter.log("Hi");
	Reporter.log("Morning",true);
}
}
