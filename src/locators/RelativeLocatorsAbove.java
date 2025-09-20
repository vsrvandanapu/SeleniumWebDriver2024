package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RelativeLocatorsAbove {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		// Load the Salesforce app
		driver.get("https://login.salesforce.com/?locale=in");
		Thread.sleep(3000);
//		driver.findElement(By.id("username")).sendKeys("srinivas@cisolutions.com");
//		Thread.sleep(3000);
	
//		driver.findElement(RelativeLocator.with(By.tagName("input")).above(By.xpath("//input[@id='Login']")))
//		.sendKeys("Selenium@1");
//		Thread.sleep(3000);
//		driver.findElement(RelativeLocator.with(By.tagName("input")).below(By.xpath("//input[@id='password']")))
//		.click();
//		driver.findElement(RelativeLocator.with(By.partialLinkText("Forgot")).toLeftOf(By.xpath("//a[text()='Use Custom Domain']")))
//		.click();
//		driver.findElement(RelativeLocator.with(By.partialLinkText("Domain")).toRightOf(By.xpath("//a[text()='Forgot Your Password?']")))
//		.click();
		driver.findElement(RelativeLocator.with(By.id("rememberUn")).near(By.xpath("//input[@id='Login']")))
		.click();
	}

}
