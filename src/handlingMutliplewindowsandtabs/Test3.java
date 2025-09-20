package handlingMutliplewindowsandtabs;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.facebook.com/");
		System.out.println("The Page title is : " + driver.getTitle());
		String windowid = driver.getWindowHandle();
		Thread.sleep(3000);
		driver.switchTo().newWindow(WindowType.TAB);
		Thread.sleep(3000);
		driver.get("https://www.gmail.com/");
		
		System.out.println(driver.getWindowHandle());
		Thread.sleep(3000);
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.google.com/");
		
		System.out.println(driver.getWindowHandle());
		Thread.sleep(3000);
		Set<String> windowIds = driver.getWindowHandles();
		List<String> ele = new ArrayList<String>();
		Iterator<String> iter = windowIds.iterator();
		while(iter.hasNext())
		{
			ele.add(iter.next());
		}
		System.out.println("Total widnowids are : " + windowIds.size());
		Thread.sleep(3000);
		System.out.println("The Page title is : " + driver.getTitle());
		// To close the thrird window
		driver.close();
		Thread.sleep(3000);
		// To switch from third page to second page
		driver.switchTo().window(ele.get(1));
		System.out.println("The Page title is : " + driver.getTitle());
		Thread.sleep(3000);
		// To close the second window
		driver.close();
		Thread.sleep(3000);
		// To switch from second page to first page
		driver.switchTo().window(ele.get(0));
		System.out.println("The Page url is : " + driver.getCurrentUrl());
		// To close the first window
		driver.close();
//		driver.quit();
		
	}

}
