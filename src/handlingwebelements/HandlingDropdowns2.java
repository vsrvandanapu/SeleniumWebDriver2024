package handlingwebelements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropdowns2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.wikipedia.org/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(3000);
		// To find the total languages in a Language's dropdown
		WebElement dropdown = driver.findElement(By.cssSelector("select#searchLanguage"));
		Select sel = new Select(dropdown);
		List<WebElement> languages = sel.getOptions();
		System.out.println("Total languages in a language's dropdown : "  + languages.size());
		for(int i = 0; i < languages.size(); i++)
		{
			System.out.println(languages.get(i).getText() + " : " + languages.get(i).getAttribute("lang"));
		}
	}

}
