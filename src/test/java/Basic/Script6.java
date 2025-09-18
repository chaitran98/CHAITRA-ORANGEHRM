package Basic;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Script6 {

	public static void main(String[] args) {
		WebDriver driver =new EdgeDriver();
		//driver.manage().window().maximize();
		//driver.get("https://www.facebook.com/");
		//driver.manage().window().minimize();
		//driver.manage().window().fullscreen();
		
		driver.get("https://www.facebook.com/");
		
		//Before maximizing
		Dimension size=driver.manage().window().getSize();
		System.out.println(size);
		System.out.println("Browser height " +size.getHeight());
		System.out.println("Browser height " +size.getWidth());
		
		//maximize the browser
		driver.manage().window().maximize();
		Dimension size1=driver.manage().window().getSize();
		System.out.println(size1);
		System.out.println("Browser height " +size1.getHeight());
		System.out.println("Browser height " +size1.getWidth());

		//setting the size
		driver.manage().window().setSize(new Dimension (400,400));
		
		//Getposition
		Point position =driver.manage().window().getPosition();
		System.out.println(position);
		System.out.println("X cordinate " +position.getX());
		System.out.println("Y cordinate " +position.getY());
		
		//setposition
		driver.manage().window().setPosition(new Point(400,400));
	}

}
