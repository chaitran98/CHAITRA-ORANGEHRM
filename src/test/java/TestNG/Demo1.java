package TestNG;
import org.testng.annotations.Test;

public class Demo1 {
	@Test(priority=0)
	public void addaccount() {
		System.out.println("account added");
	}
	@Test(priority=1)
	public void removeaccount() {
		System.out.println("account removed");
	}
	@Test(priority=2)
	public void deleteaccount() {
		System.out.println("account deleted");
	}
	

}
