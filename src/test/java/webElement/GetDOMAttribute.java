package webElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetDOMAttribute {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");

		WebElement searchBox = driver.findElement(By.id("small-searchterms"));

		
		System.out.println("Before typing:");
		System.out.println("Attribute: " + searchBox.getDomAttribute("value"));
		System.out.println("Property : " + searchBox.getDomProperty("value"));

		
		searchBox.clear();
		searchBox.sendKeys("Laptop");


		System.out.println("After typing:");
		System.out.println("Attribute: " + searchBox.getDomAttribute("value"));
		System.out.println("Property : " + searchBox.getDomProperty("value"));

		driver.quit();
	}
}
