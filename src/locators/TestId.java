package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestId {
	
	public static void main(String[] args) {
		// Launch chrome browser     
		WebDriver driver = new ChromeDriver();
		// Load the facebook app
		driver.get("https://www.facebook.com/");
		// Enter Email address as "admin@gmail.com"
		driver.findElement(By.id("email")).sendKeys("admin@gmail.com");
		// Enter password as "12345"
		driver.findElement(By.id("pass")).sendKeys("12345");
		// To click on Login button
	}

}
