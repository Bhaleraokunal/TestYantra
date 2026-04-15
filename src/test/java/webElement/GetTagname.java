package webElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTagname {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver() ;
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		
		String tagName = driver.findElement(By.id("newsletter-subscribe-button")).getTagName() ;
		
		System.out.println(tagName);
		
		driver.quit();
	}
}
