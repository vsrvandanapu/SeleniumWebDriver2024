package handlingwebelements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingDropdowns3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.wikipedia.org/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(3000);
		// To find the total languages in a language's dropdown
		List<WebElement> languages = driver.findElements(By.tagName("option"));
		System.out.println("Total languages in a dropdown is : " + languages.size());
		for(WebElement lang : languages)
		{
			System.out.println(lang.getText() + " : " + lang.getAttribute("value"));
		}
	}

}
