package handlingwebelements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingLabels {
	/*
	 * getText() : Get the visible (i.e. not hidden by CSS) text of this element,
	 * including sub-elements.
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
        String expResult = "Healthcare 2Program";
		// To validate the 'Healthcare Program' lable text value
		String actResult = driver.findElement(By.xpath("(//label[@class='col-sm-offset-3 col-sm-2 control-label'])[2]")).getText();
		System.out.println("The label name value is : " + actResult);
		if(expResult.equals(actResult))
		{
			System.out.println("Testcase is Passed..");
		}
		else
		{
			System.out.println("Testcase is Failed..");
		}

	}

}
