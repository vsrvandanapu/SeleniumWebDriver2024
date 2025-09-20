package handlingTables;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test2 {
	public static WebDriver driver;
	
	
	public static boolean isElementPresent(String locator) {
		
		int size = driver.findElements(By.xpath(locator)).size();
		if(size == 0)
		{
			return false;
		}
		else
		{
			return true;
		}
	}

	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://money.rediff.com/gainers/bsc/daily/groupa?");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		
		// To verif the element presence
//		System.out.println(Test2.isElementPresent("//table[@class='dataTable']/tbody/tr[1]/td[1]/a/td[1]"));
//		System.out.println(isElementPresent("//table[@class='dataTable']/tbody/tr[1]/td[1]/a/td[1]"));
		
		// To find the total rows
		int i = 1;
		int rowCount = 0;
		while(Test2.isElementPresent("//table[@class='dataTable']/tbody/tr["+i+"]/td[1]/a"))
		{
			rowCount++; //rowCount = rowCount + 1;
			i++; // i = i + 1;
		}
		System.out.println("Total rows are : " + rowCount);
		int j = 1;
		int colCount = 0;
		// To find the total cols
		while(Test2.isElementPresent("//table[@class='dataTable']/tbody/tr[1]/td["+j+"]"))
		{
			colCount++;
			j++;
		}
		System.out.println("Total cols are : " + colCount);
		// To fetch the data from the table
		for(int rowNo = 1; rowNo <= rowCount; rowNo++)
		{
			for(int colNo = 1; colNo <= colCount; colNo++)
			{
				System.out.print(driver.findElement(By.xpath("//table[@class='dataTable']/tbody/tr["+rowNo+"]/td["+colNo+"]")).getText()+ "  ");
			}
			System.out.println();
		}

	}
}
