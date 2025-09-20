package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestName {
	// To organize the imports : Ctrl + Alt + O
	public static void main(String[] args) throws InterruptedException {
		// Launch chrome browser
		WebDriver driver = new ChromeDriver();
		// Load the orange HRM app(https://opensource-demo.orangehrmlive.com/web/index.php/auth/login)
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		// Enter Username as "Admin"
		driver.findElement(By.name("username")).sendKeys("admin");
		// Enter password as "admin123"
		driver.findElement(By.name("password")).sendKeys("admin123");

	}

}
