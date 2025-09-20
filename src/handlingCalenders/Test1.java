package handlingCalenders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		// To switch to frame from homepage with help of frame index no
		driver.switchTo().frame(0);
		Thread.sleep(3000);
		// To enter the date in Datefield as "07/08/2024"
		driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("07/08/2024");
		
	}
/*
 Exception in thread "main" org.openqa.selenium.NoSuchElementException: 
 no such element: Unable to locate element: {"method":"xpath","selector":"//input[@id='datepicker']"}
 	at handlingCalenders.Test1.main(Test1.java:18)
 */
}
