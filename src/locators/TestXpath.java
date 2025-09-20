package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestXpath {
	// To organize the imports : Ctrl + Alt + O
	public static void main(String[] args) throws InterruptedException {
		
		
		// Launch chrome browser
		WebDriver driver = new ChromeDriver();
		// Load the orange parabank app
		driver.get("https://parabank.parasoft.com/parabank/index.htm");
		Thread.sleep(6000);
		// Enter username as "Admin"
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		Thread.sleep(2000);
		// Enter password as "admin123"
		driver.findElement(By.xpath("//input[@class='input' and @type='password']")).sendKeys("admin123");
		// driver.findElement(By.xpath("//input[@class='input'][@name='password']")).sendKeys("admin123");
		/*
	
		 // Launch chrome browser
		WebDriver driver = new ChromeDriver();
		// Load the facebook app
		driver.get("https://www.facebook.com/");
		// Enter Email address as "admin@gmail.com"
		driver.findElement(By.xpath("//input[@aria-label='Email address or phone number']")).sendKeys("abcdef");
		// Enter password as "12345"
		driver.findElement(By.xpath("//input[@class='inputtext _55r1 _6luy _9npi']")).sendKeys("123231");
			 */
		/*
		 Exception in thread "main" org.openqa.selenium.NoSuchElementException: no such element: 
		 Unable to locate element: {"method":"xpath","selector":"//input[@type='Password']"}
		 	at locators.TestXpath.main(TestXpath.java:20)
		 */
		

	}

}
