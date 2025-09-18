package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Demo15 {
	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys("REDMI 9 Activ (Coral Green, 128 GB)");
		driver.findElement(By.xpath("//button[@class='_2iLD__']")).click();
        String val=driver.findElement(By.xpath("//div[@class='KzDlHZ']/..//span[@class='Wphh3N']")).getText();
        System.out.println(val);
	}

}
