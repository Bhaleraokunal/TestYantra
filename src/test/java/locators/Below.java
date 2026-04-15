package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Below {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demoapps.qspiders.com/ui?scenario=1");
        Thread.sleep(3000);

        WebElement ref = driver.findElement(By.xpath("//section[text()='Button']"));

        driver.findElement(
            RelativeLocator.with(By.tagName("section")).below(ref)
        ).click();

        Thread.sleep(3000);
        driver.quit();
    }
}
