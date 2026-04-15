package webElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetText {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver() ;
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		String vote = driver.findElement(By.xpath("//h2[@class='product-title']/a")).getText() ;
		
		System.out.println(vote);
		
		driver.quit();
	}
}
