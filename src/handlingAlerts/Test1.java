package handlingAlerts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test1 {
/*
 switchTo() : Send future commands to a different frame or window.
 alert()    : Switches to the currently active modal dialog for this particular driver instance.
 */
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.rediff.com/");
		// To click on 'sign in' link
		WebElement element = driver.findElement(By.xpath("//a[text()='Sign in']"));
		try {
			element.click();
		}catch(StaleElementReferenceException se) {
			element.click();
			System.out.println(se.getMessage());
		}
		// To click on 'sign in' button
		driver.findElement(By.xpath("//input[@value='Sign in']")).click();
		Thread.sleep(2000);
		// To switch to alert
		driver.switchTo().alert();
		//To accept the alert
		driver.switchTo().alert().accept();
		Thread.sleep(2000);
		// To enter the user name as "yasaswini"
		driver.findElement(By.xpath("//input[@id='login1']")).sendKeys("yasaswini");
	}
/*
Exception in thread "main" org.openqa.selenium.UnhandledAlertException: 
unexpected alert open: {Alert text : Please enter a valid user name}
	at handlingAlerts.Test1.main(Test1.java:21)

Exception in thread "main" org.openqa.selenium.StaleElementReferenceException: 
stale element reference: stale element not found in the current frame
at handlingAlerts.Test1.main(Test1.java:20)
 */
}
