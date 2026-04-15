package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class ToRightOf {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demoapps.qspiders.com/ui/checkbox?sublist=0");
        Thread.sleep(3000);

        WebElement ref = driver.findElement(By.xpath("//input[@id='domain_a']"));

        driver.findElement(
            RelativeLocator.with(By.tagName("input")).toRightOf(ref)
        ).click();

        Thread.sleep(3000);
        driver.quit();
    }
}