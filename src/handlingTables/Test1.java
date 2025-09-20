package handlingTables;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://money.rediff.com/gainers/bsc/daily/groupa?");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		
//		// To verif the element presence
//		WebElement ele = driver.findElement(By.xpath("//table[@class='dataTable']/tbody/tr[1]/td[1]/a/td[1]"));
//		System.out.println(ele.isDisplayed());
	
	}
/*
 Exception in thread "main" org.openqa.selenium.NoSuchElementException: no such element: 
 Unable to locate element: {"method":"xpath","selector":"//table[@class='dataTable']/tbody/tr[1]/td[1]/a/td[1]"}
 at handlingTables.Test1.main(Test1.java:20)
 */
}
