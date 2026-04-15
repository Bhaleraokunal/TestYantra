package locators;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver() ;
		driver.manage().window().maximize();;
		driver.get("https://demowebshop.tricentis.com/");
		
		
		
		//Locators.......
		
		//driver.findElement(By.id("small-searchterms")).sendKeys("Kunal");
		
		//driver.findElement(By.name("q")).sendKeys("Kunal");
		
		Thread.sleep(1000);
		
		//driver.findElement(By.linkText("Log in")).click() ;
		
		
		//driver.findElement(By.partialLinkText("Log")).click();
		
//		List<WebElement> var = driver.findElements(By.tagName("a"));
//		
//		for (WebElement webElement : var) {
//			
//			System.out.println(webElement.getText());
//		}
		
		WebElement var = driver.findElement(By.xpath("//input[@type='submit']")) ;
		
		
		driver.findElement(RelativeLocator.with(By.tagName("input")).toLeftOf(var)).sendKeys("Kunal");
	}
}
