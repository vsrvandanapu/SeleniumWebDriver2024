package handlingCalenders;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		// To switch to frame from homepage with help of frame index no
		driver.switchTo().frame(0);
		// To enter the date in Datefield as "07/08/2024"
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		Thread.sleep(3000);
		List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//following::tr/td/a"));
		System.out.println("Total Dates are : " + allDates.size());
		for(int i = 0; i < allDates.size(); i++)
		{
			WebElement dayEle = allDates.get(i);
			String dayValue = dayEle.getText();
			if(dayValue.equals("7"))
			{
				dayEle.click();
			}
			//System.out.println(dayValue);
		}
		/*
		Iterator<WebElement> iter = allDates.iterator();
		while(iter.hasNext())
		{
			WebElement ele = iter.next();
			System.out.println(ele.getText());
		}*/
		/*
		for(WebElement dateEle : allDates)
		{
			System.out.println(dateEle.getText());
		}*/
	}
}