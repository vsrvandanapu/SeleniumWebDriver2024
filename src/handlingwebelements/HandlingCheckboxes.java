package handlingwebelements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingCheckboxes {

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
		// To validate the 'Apply for hospital readmission' 
		WebElement chkBox = driver.findElement(By.xpath("//input[@name='hospital_readmission']"));
		boolean status = chkBox.isSelected();
		System.out.println("Apply for hospital readmission checkbox status : " + status); // false
		Thread.sleep(3000);
		chkBox.click();
		status = chkBox.isSelected();
		System.out.println("Apply for hospital readmission checkbox status : " + status); //true
	}

}
