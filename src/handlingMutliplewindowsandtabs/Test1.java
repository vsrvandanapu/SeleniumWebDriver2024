package handlingMutliplewindowsandtabs;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.sbicard.com/");
		String windowId = driver.getWindowHandle();
		System.out.println("Home Page :" + windowId);
		System.out.println("~~~~~~~~~~~~~~~~~~~");
		Thread.sleep(3000);
		// To click on the Login link
		driver.findElement(By.xpath("(//a[text()='Login'])[2]")).click();
		
		Thread.sleep(3000);
		System.out.println(driver.getWindowHandle());
//		System.out.println(driver.getWindowHandles().size());
		Set<String> windowids = driver.getWindowHandles();
		
		
		Iterator<String> iter = windowids.iterator();
		List<String> ele = new ArrayList<String>();
		while(iter.hasNext())
		{
			ele.add(iter.next());
		}
		System.out.println("Total window handler ids are : " +windowids.size());
		// To switch from home page to login page
		driver.switchTo().window(ele.get(1));
		// To click on the User Id
		driver.findElement(By.xpath("//a[@id='selectUserSection']")).click();
		Thread.sleep(3000);
		// To enter the user name as "Yasaswini"
		driver.findElement(By.xpath("//input[@id='user_id']")).sendKeys("Yasaswini");
		
		Thread.sleep(3000);
		// To close the login page window(2nd page)
		driver.close();
		// To switch from login page to Home page
//		driver.switchTo().window(ele.get(0));
		driver.switchTo().window(windowId);
		Thread.sleep(3000);
		// To close the howe page window(1st page)
		driver.close();
		
		

	}
/*
 Exception in thread "main" org.openqa.selenium.NoSuchElementException: no such element: 
 Unable to locate element: {"method":"xpath","selector":"//li[@id='selectUserSection']"}
 at handlingMutliplewindowsandtabs.Test1.main(Test1.java:21)		
 */
/*
 Exception in thread "main" org.openqa.selenium.NoSuchWindowException: no such window: target window already closed
 at handlingMutliplewindowsandtabs.Test1.main(Test1.java:52)
 */
}
