package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestClassName {
	//	findElement(By by) : 	Find the first WebElement using the given method.
	public static void main(String[] args) throws InterruptedException {
		// Launch chrome browser
		WebDriver driver = new ChromeDriver();
		// Load the opencart app - parabank.parasoft.com/parabank/index.htm
		driver.get("https://parabank.parasoft.com/parabank/index.htm");
		// Enter username as "Admin"
		driver.findElement(By.className("input")).sendKeys("admin");
		Thread.sleep(3000);
		// Enter password as "admin123"
		driver.findElement(By.name("password")).sendKeys("admin123");
		

	}

}
