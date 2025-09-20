package handlingwebelements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingLinks {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.wikipedia.org/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(3000);
		// To find the total links in a webpage
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Total links in a webpage is : " + links.size());
		System.out.println("=================================");
		for(int i = 0; i < links.size(); i++)
		{
			System.out.println(links.get(i).getText() + " ----->  " + links.get(i).getAttribute("href"));
		}
	}

}
