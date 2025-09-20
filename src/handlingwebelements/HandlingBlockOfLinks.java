package handlingwebelements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingBlockOfLinks {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.wikipedia.org/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(3000);
		// To find the total links in a block or section of a webpage
		WebElement block = driver.findElement(By.xpath("//body[@id='www-wikipedia-org']/footer/nav"));
		List<WebElement> blockOfLinks = block.findElements(By.tagName("a"));
		System.out.println("Total links in a section or block of a Web Page is :  " + blockOfLinks.size());
		for (WebElement link : blockOfLinks) {
			System.out.println(link.getText() +" ----> " + link.getAttribute("href"));
		}
	}

}
