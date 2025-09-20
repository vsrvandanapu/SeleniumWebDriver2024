package synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test2ImplicitWait_PageLoadTimeout {

	
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://login.yahoo.com/?.src=ym&pspid=1197806870&activity=header-signin&.lang=en-US&.intl=us&.done=https%3A%2F%2Fmail.yahoo.com%2Fd");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Enter email id as "swarag_nivas"
		driver.findElement(By.xpath("//input[@id='login-username']")).sendKeys("swarag_nivas");
		// To click on next button
		driver.findElement(By.xpath("//input[@id='login-signin']")).click();
		// To enter the password
		driver.findElement(By.xpath("//input[@id='login-passwd']")).sendKeys("123456");
		// To click on the Next button
		driver.findElement(By.xpath("//button[@id='login-signin']")).click();
		System.out.println(driver.findElement(By.xpath("//input[@id='mbr-forgot-link']//preceding::p[1]")).getText());
	}
}
