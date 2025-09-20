package synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class Test3ExplicitWait_FluentWait {

	
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://login.yahoo.com/?.src=ym&pspid=1197806870&activity=header-signin&.lang=en-US&.intl=us&.done=https%3A%2F%2Fmail.yahoo.com%2Fd");
		driver.manage().window().maximize();
		//Enter email id as "swarag_nivas"
		driver.findElement(By.xpath("//input[@id='login-username']")).sendKeys("swarag_nivas");
		// To click on next button
		driver.findElement(By.xpath("//input[@id='login-signin']")).click();
//		Thread.sleep(10000);
		
		// To enter the password
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
			       .withTimeout(Duration.ofSeconds(30))
			       .pollingEvery(Duration.ofSeconds(5))
			       .ignoring(NoSuchElementException.class);
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='login-passwd']"))).sendKeys("123456");
		// To click on the Next button
		driver.findElement(By.xpath("//button[@id='login-signin']")).click();
//		Thread.sleep(10000);
		System.out.println(driver.findElement(By.xpath("//input[@id='mbr-forgot-link']//preceding::p[1]")).getText());
	}
}
