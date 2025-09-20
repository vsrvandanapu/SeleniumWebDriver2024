package handlingwebelements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandingTextBox {
/*
 WebElement : It is an interface.
 It represents an HTML element. 
 Generally, all interesting operations to do with interacting with a page will be performed through this interface.
 	sendKeys​(java.lang.CharSequence... keysToSend) :  Use this method to simulate typing into an element, which may set its value.
 	clear()	: If this element is a form entry element, this will reset its value.
 	click()	: Click this element.
 	getTagName() : Get the tag name of this element.
 		submit() : If this current element is a form, 
 					or an element within a form, then this will be submitted to the remote server.
 */
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://katalon-demo-cura.herokuapp.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		//|To click on the "Make Appointment' 
		driver.findElement(By.linkText("Make Appointment")).click();
		//int a = 10;
		// To enter the E-Mail Address as "yasaswini@gmail.com"
		WebElement txtBox = driver.findElement(By.xpath("//input[@id='txt-username']"));
		txtBox.sendKeys("yasaswini@gmail.com");
		Thread.sleep(3000);
		// To get the element tagname
		System.out.println("The username tag name : " + txtBox.getTagName());
		
		Thread.sleep(3000);
		// To clear the E-Mail Address value
		txtBox.clear();
		Thread.sleep(3000);
		// To enter the E-Mail Address as "John Doe"
		txtBox.sendKeys("John Doe");
		Thread.sleep(3000);
	//	int b = 20;
		// To enter the password as "ThisIsNotAPassword"
		driver.findElement(By.xpath("//input[@id='txt-password']")).sendKeys("ThisIsNotAPassword");
		/*
		 WebElement pwd = driver.findElement(By.xpath("//input[@id='txt-password']"));
		pwd.sendKeys("ThisIsNotAPassword");
		 */
		Thread.sleep(3000);
		// To click on the E-Mail Address textbox
		txtBox.click();
		
	}

}
