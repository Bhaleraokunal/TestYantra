package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByEndsWith {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.irctc.co.in/nget/train-search");
        Thread.sleep(3000);

        WebElement output = driver.findElement(
            By.xpath("//div[ends-with(text(),'DISHA')]")
        );

        System.out.println(output.getText());

        driver.quit();
    }
}
