package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByAxies1 {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demoapps.qspiders.com/ui?scenario=1");

        Thread.sleep(2000);
        driver.findElement(By.xpath("//section[text()='XPath']")).click();

        Thread.sleep(2000);
        driver.findElement(By.xpath("//section[text()='Single Elements']")).click();

        Thread.sleep(2000);

        WebElement price = driver.findElement(
            By.xpath("//div[@data-aos='fade-right']/following-sibling::div/descendant::span")
        );

        System.out.println(price.getText());

        Thread.sleep(4000);
        driver.quit();
    }
}
