package Popup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Demo4 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.prokabaddi.com/standings");
        WebElement val = driver.findElement(By.xpath("//p[text()='Jaipur Pink Panthers']/../../../..//div[@class='table-data score-diff']"));
        System.out.println(val.getText());
        /*Thread.sleep(5000); 
        WebElement played = driver.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../..//div[@class='table-data matches-play']"));
        WebElement wins = driver.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../..//div[@class='table-data matches-won']"));
        WebElement losses = driver.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../..//div[@class='table-data matches-lost']"));
        WebElement points = driver.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../..//div[@class='table-data points']"));
        System.out.println("Haryana Steelers Stats:");
        System.out.println("P (Played): " + played.getText());
        System.out.println("W (Wins): " + wins.getText());
        System.out.println("L (Losses): " + losses.getText());
        System.out.println("Pts (Points): " + points.getText());
        driver.quit();*/
    }
}