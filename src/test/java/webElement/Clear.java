package webElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Clear {

public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		//performing the Click operation on submit button.
		WebElement search = driver.findElement(By.id("small-searchterms")) ;
		
		//sendig the value to search text area
		search.sendKeys("Computer");
		
		search.clear() ;
		
		
		Thread.sleep(1000) ;
		driver.quit();
	}

}
