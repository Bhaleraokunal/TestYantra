package webElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetCssValue {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver() ;
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		String attributeCssCalue = driver.findElement(By.xpath("//input[@type='text']")).getCssValue("color") ;
		
		System.out.println(attributeCssCalue);
	}
}
