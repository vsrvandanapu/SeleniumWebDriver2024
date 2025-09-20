package handlingwebelements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingTextAreaField {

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
		// To enter the text value as "Selenium is an automation tool and it is open source tool" in text area filed(Area of Interest)
		WebElement txtAreaField = driver.findElement(By.xpath("//textarea[@id='txt_comment']"));
		txtAreaField.sendKeys("Selenium is an automation tool and it is open source tool and it has 4 components");
	}

}
