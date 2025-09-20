package handlingIframes;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_submit_get");
		
		Thread.sleep(3000);
		// To find the total iframes in the app
		List<WebElement> iFrames = driver.findElements(By.tagName("iframe"));
		System.out.println("Total iframes in a web page is : " + iFrames.size());
		System.out.println("=========================");
		for(WebElement frame : iFrames)
		{
			System.out.println(frame.getAttribute("id"));
		}
		System.out.println("=========================");
		Thread.sleep(3000);
		// To switch from home page to frame or iframe with the help of IframeName attribute or Iframe ID attribute
		driver.switchTo().frame("iframeResult");
		
		// To click on the Try it button
		driver.findElement(By.xpath("//button[text()='Try it']")).click();
		Thread.sleep(3000);
		// To switch back to home page from Iframe
		driver.switchTo().defaultContent();
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		// To find the total iframes in the app
		List<WebElement> iFramesHome = driver.findElements(By.tagName("iframe"));
		System.out.println("Total iframes in a web page is : " + iFramesHome.size());
		System.out.println("=========================");
		for(WebElement frameHome : iFramesHome)
		{
			System.out.println(frameHome.getAttribute("name"));
		}
		System.out.println("=========================");
		
		

	}
/*
 Exception in thread "main" org.openqa.selenium.NoSuchElementException: 
 no such element: Unable to locate element: {"method":"xpath","selector":"//button[text()='Try it']"}
 at handlingIframes.Test1.main(Test1.java:17)
 */
}
