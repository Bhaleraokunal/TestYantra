package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ID {

	public static void main(String[] kunal) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/"); 
		
		
		//Locating an search bar element on web page.....
		
		driver.findElement(By.id("small-searchterms")).sendKeys("Kunal") ;
		
		driver.quit() ;
	}
}
