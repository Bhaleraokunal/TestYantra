package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathBySurrounding {
public static void main(String[] args) throws InterruptedException {
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://demowebshop.tricentis.com/");
driver.findElement(By.partialLinkText("Gift")).click();
driver.findElement(By.xpath("//a[text()='$50 Physical Gift Card']/../../..//input[@type='button']")).click();
Thread.sleep(3000);
driver.quit();
}
}
