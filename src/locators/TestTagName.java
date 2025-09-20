package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestTagName {

	public static void main(String[] args) throws InterruptedException {

		// Launch Firfox browser
		WebDriver driver = new FirefoxDriver();
		// Load the sample app - 
		driver.get("file:///C:/Users/A1/Desktop/LoginPage.html");
		// Enter username as "Admin"
		driver.findElement(By.tagName("input")).sendKeys("Admin");
		// Enter password as "admin123"
		driver.findElement(By.id("pass word")).sendKeys("admin123");
		Thread.sleep(3000);
		// To click on Login button
		driver.findElement(By.name("login")).click();
	}

}
