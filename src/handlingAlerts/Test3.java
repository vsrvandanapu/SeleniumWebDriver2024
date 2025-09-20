package handlingAlerts;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Test3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/A1/Desktop/alertEx.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// Alert box
		// To click on the Alert button
		driver.findElement(By.xpath("//button[text()='Alerts']")).click();
		Thread.sleep(3000);
		// To switch to alert
		Alert obj = driver.switchTo().alert();
		// To capture the alert text message
		System.out.println("The Alert box text Message is : \n" + obj.getText());
		// To accept the alert
		obj.accept();
		
		Thread.sleep(3000);
		//Confirm Box
		
		// To click on the Confirm button
		driver.findElement(By.xpath("//button[text()='Confirm']")).click();
		
		Thread.sleep(3000);
		// To switch to alert
		Alert alertObj = driver.switchTo().alert();
		// To capture the alert text message
		System.out.println("The Alert box text Message is : \n" + alertObj.getText());
		// To dismiss the alert
		alertObj.dismiss();
		Thread.sleep(3000);
		//Prompt Box
		// To click on the Prompt button
		driver.findElement(By.xpath("//button[text()='Prompt']")).click();
		Thread.sleep(3000);
		// To switch to alert
		driver.switchTo().alert();
		// To capture the alert text message
		System.out.println("The Alert box text Message is : \n" + driver.switchTo().alert().getText());
		// To enter the name as "Yasaswini"
		driver.switchTo().alert().sendKeys("Yasaswini");
		Thread.sleep(3000);
		// To accept the alert
		driver.switchTo().alert().accept();
	}

}
