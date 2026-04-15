package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathByMultipleAttributes {
public static void main(String[] args) throws InterruptedException {
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://demowebshop.tricentis.com/");
driver.findElement(By.xpath("//input[@type='button' and @value='Subscribe']")).click();
Thread.sleep(3000);
driver.quit();
}
}
