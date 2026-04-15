package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByAttributes {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.lenskart.com/");
        Thread.sleep(3000);

        driver.findElement(By.xpath("//input[@type='search']")).sendKeys("EyeGlasses");

        Thread.sleep(3000);
        driver.quit();
    }
}