package webElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAriaRole {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver() ;
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		String ariaRole = driver.findElement(By.id("newsletter-subscribe-button")).getAriaRole() ;
		
		System.out.println(ariaRole);
		
	}
	
	//newsletter-subscribe-button
}
