package webElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAccessibleName {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver() ;
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		String accessName = driver.findElement(By.xpath("//input[@type='text']")).getAccessibleName() ;
		
		System.out.println(accessName);
		
		driver.quit();
	}
}
