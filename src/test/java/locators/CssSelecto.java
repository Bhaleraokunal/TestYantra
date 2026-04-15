package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelecto {

public static void main(String[] args) {
	
	WebDriver driver = new ChromeDriver() ;
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	
//	driver.findElement(By.cssSelector("input[id='small-searchterms']")).sendKeys("Kunal");
	
//	driver.findElement(By.xpath("//input[@type='submit']")).click();
	
	
//	driver.findElement(By.xpath("//a[text()='Log in']")).click();
	
	
	//driver.findElement(By.xpath("//a[contains(text(),'Log')]")).click();
//	
//	driver.findElement(By.xpath("//input[@type='button'  and @id='newsletter-subscribe-button']")).click() ;
//	
//	
//	driver.findElement(By.xpath("//input[@type='text']/following-sibling::input")).click();
	
	
//	driver.findElement(By.xpath("(//input[@type='button'])[1]")).click();
	
	
	driver.findElement(By.xpath("//span[starts-with(text(),'Shopping ')]")).click();
}
}
