package actionsClass;

import java.util.List;

import javax.xml.datatype.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CloseShadow {
	
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/");
		
		driver.findElement(By.xpath("//p[.='UI Testing Concepts']")).click();

		// Click Shadow section
		driver.findElement(By.xpath("//section[contains(text(),'Shadow')]")).click();
		driver.findElement(By.xpath("(//section[contains(text(),'Shadow')])[2]")).click();

		List<WebElement> shadowHosts = driver.findElements(By.cssSelector("form .my-3"));

		SearchContext usernameShadow = shadowHosts.get(0).getShadowRoot();
		usernameShadow.findElement(By.cssSelector("input"))
		              .sendKeys("Pradyumna");

		SearchContext passwordShadow = shadowHosts.get(1).getShadowRoot();
		passwordShadow.findElement(By.cssSelector("input"))
		              .sendKeys("Ramachandra");
	}

}
