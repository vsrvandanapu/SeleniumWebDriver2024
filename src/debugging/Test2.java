package debugging;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test2 {

	
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://login.yahoo.com/?.src=ym&pspid=1197806870&activity=header-signin&.lang=en-US&.intl=us&.done=https%3A%2F%2Fmail.yahoo.com%2Fd");
		//Enter email id as "swarag_nivas"
		driver.findElement(By.xpath("//input[@id='login-username']")).sendKeys("swarag_nivas");
		// To click on next button
		driver.findElement(By.xpath("//input[@id='login-signin']")).click();
		Thread.sleep(3000);
		// To enter the password
		driver.findElement(By.xpath("//input[@id='login-passwd']")).sendKeys("1234");
		driver.findElement(By.xpath("//button[@value='Next']")).click();
		System.out.println(driver.findElement(By.xpath("//p[@data-error='messages.ERROR_INVALID_PASSWORD']")).getText());
	}
/*
 Exception in thread "main" org.openqa.selenium.NoSuchElementException: no such element: 
 Unable to locate element: {"method":"xpath","selector":"//input[@id='login-passwd']"}
 at debugging.Test1.main(Test1.java:20)
 */
}
