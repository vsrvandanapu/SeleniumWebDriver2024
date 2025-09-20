package handlingwebelements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingRadioButtons {
/*
 	isSelected() : Determine whether or not this element is selected or not.
 */
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://katalon-demo-cura.herokuapp.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(3000);
		driver.findElement(By.partialLinkText("Appointment")).click();
		driver.findElement(By.id("txt-username")).sendKeys("John Doe");
		driver.findElement(By.id("txt-password")).sendKeys("ThisIsNotAPassword");
		driver.findElement(By.id("btn-login")).click();
		Thread.sleep(3000);
		
		// To validate the 'Medicare' radio button is selected or not?
		WebElement rBtnMedicare = driver.findElement(By.xpath("//input[@value='Medicare']"));
		System.out.println("Medicare Radio Button selection status : " + rBtnMedicare.isSelected()); // true
		// To validate the 'None' radio button is selected or not?
		WebElement rBtnNone = driver.findElement(By.xpath("//input[@value='None']"));
		boolean status = rBtnNone.isSelected();
		System.out.println("None Radio Button selection status : " + status); // false
		Thread.sleep(3000);
		// To select the 'None' radio button
		rBtnNone.click();
		// To validate the 'None' radio button is selected or not?
		 status = rBtnNone.isSelected();
		System.out.println("None Radio Button selection status : " + status); // true
	}

}
