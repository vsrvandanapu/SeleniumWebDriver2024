package handlingwebelements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingButtons {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		// To click on the 'Login' button
		WebElement btn = driver.findElement(By.xpath("//button[@name='login']"));
		// To get the element tagname
		System.out.println("The button tag name is : " + btn.getTagName());
//		btn.click();
		btn.submit();
	
		
		Thread.sleep(3000);
		System.out.println("The error message1 is : " + driver.findElement(By.xpath("//form[@id='login_form']//following::div[2]")).getText());
		Thread.sleep(2000);
		System.out.println("The error message2 is : " + driver.findElement(By.xpath("//form[@id='login_form']//following::div[3]")).getText());
	}

}
