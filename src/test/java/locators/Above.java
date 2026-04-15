package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.locators.RelativeLocator.RelativeBy;

public class Above {
//    public static void main(String[] args) throws InterruptedException {
//
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//
//        driver.get("https://www.instagram.com/");
//        Thread.sleep(3000);
//
//        WebElement ref = driver.findElement(By.xpath("//input[@name='pass']"));
//
//        driver.findElement(
//            RelativeLocator.with(By.tagName("input")).above(ref)
//        ).sendKeys("kunal123");
//
//        Thread.sleep(3000);
//        driver.quit();
//    }
	
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver() ;
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		WebElement reff = driver.findElement(By.xpath("//input[@type='submit']"));
		
		//driver.findElement(RelativeLocator.with(By.tagName("span")).above(reff)).click();
		
		RelativeLocator r = new RelativeLocator() ;
		
		RelativeBy var = r.with(By.tagName("span")) ;
		
		driver.findElement(var.above(reff)).sendKeys("Kunal")
		;
		
		driver.quit();
	}
}
