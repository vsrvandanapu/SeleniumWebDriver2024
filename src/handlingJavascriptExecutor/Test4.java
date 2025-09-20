package handlingJavascriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test4 {
/*
 To get an element by ID in JavaScript, you can use the document.getElementById() method. 
 This method takes the ID of the element as an argument and returns the element object.

 */
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		// To open the application with the help of Javascript
		js.executeScript("window.location='https://login.salesforce.com/?locale=in';");
		String title = (String) js.executeScript("return document.title;");
		System.out.println("The page title is : " + title);
		// To enter the 'Username' as "srinivas@cisolutions.com"  with the help of Javascript
		js.executeScript("document.getElementById('username').value = 'srinivas@cisolutions.com';");
		Thread.sleep(3000);
		// To enter the 'Password' as "Selenium@1"  with the help of Javascript
		WebElement pwdEle = driver.findElement(By.cssSelector("input#password"));
		js.executeScript("arguments[0].value='Selenium@1';", pwdEle);
		//js.executeScript("document.getElementById('password').value = 'Selenium@1';");
		Thread.sleep(3000);
		// To click on the 'Login' button using 'Javascript'
		WebElement btn = driver.findElement(By.cssSelector("input#Login"));
		js.executeScript("arguments[0].click();", btn);
		//js.executeScript("document.getElementById('Login').click();");
		/*
		 	// To enter the 'Username' as "srinivas@cisolutions.com"  with the help of Javascript
		js.executeScript("document.getElementById('username').value = 'srinivas@cisolutions.com';");
		Thread.sleep(3000);
		// To enter the 'Password' as "Selenium@1"  with the help of Javascript
		js.executeScript("document.getElementById('password').value = 'Selenium@1';");
		Thread.sleep(3000);
		// To click on the 'Login' button using 'Javascript'
		js.executeScript("document.getElementById('Login').click();");
		 */
	}

}
