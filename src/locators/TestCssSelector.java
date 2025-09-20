package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCssSelector {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		// Launch chrome browser
		WebDriver driver = new ChromeDriver();
		// Load the parabank
		driver.get("https://parabank.parasoft.com/parabank/index.htm");
		Thread.sleep(6000);
		// Enter Email address as "Admin"
		driver.findElement(By.cssSelector("input[class='input'][name='username']")).sendKeys("admin");
		Thread.sleep(4000);
		// Enter password as "1234"
		driver.findElement(By.cssSelector("input[class='input'][type='password']")).sendKeys("1234");
	}

}
