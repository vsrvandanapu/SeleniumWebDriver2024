package handlingwebelements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropdowns {
/*
 selectByVisibleText​(java.lang.String text)	: Select all options that display text matching the argument.
 	selectByIndex​(int index)				: Select the option at the given index.
 	selectByValue​(java.lang.String value)	: Select all options that have a value matching the argument.
 	getOptions() 							: All options belonging to this select tag
 	getText()								: Get the visible (i.e. not hidden by CSS) text of this element, including sub-elements.
 */
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.wikipedia.org/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(3000);
		// To select the 'Dansk' value under languages dropdown
		//driver.findElement(By.xpath("//select[@id='searchLanguage']")).sendKeys("Dansk");
		WebElement languagesDropdown = driver.findElement(By.xpath("//select[@id='searchLanguage']"));
		// To create an object for Select class
		Select sel = new Select(languagesDropdown);
		// To select the 'Dansk' value under languages dropdown with the help of selectByVisibleText()
		sel.selectByVisibleText("Dansk");
		Thread.sleep(3000);
		// To select the 'Hindi' value under languages dropdown with the help of selectByIndex()
		sel.selectByIndex(25);
		Thread.sleep(3000);
		// To select the 'Tamil' value under languages dropdown with the help of selectByValue()
		sel.selectByValue("ta");
	}
}
