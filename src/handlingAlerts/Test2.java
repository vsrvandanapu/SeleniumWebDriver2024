package handlingAlerts;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.get("https://www.rediff.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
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
		Alert alertObj = driver.switchTo().alert();
		// To capture the alert text message
		System.out.println("The alert text value : " + alertObj.getText());
		//To dismiss the alert
		alertObj.dismiss();
		Thread.sleep(2000);
		// To enter the user name as "yasaswini"
		driver.findElement(By.xpath("//input[@id='login1']")).sendKeys("yasaswini");
	}
}
