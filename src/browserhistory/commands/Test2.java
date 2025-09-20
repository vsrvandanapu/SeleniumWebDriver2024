package browserhistory.commands;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test2 {
/*
 navigate() : An abstraction allowing the driver to access the browser's history and to navigate to a given URL.
 to(String url) : Load a new web page in the current browser window.
 back() : Move back a single "item" in the browser's history.
 forward(): Move a single "item" forward in the browser's history.
 refresh(): refresh the current page
 */
	public static void main(String[] args) throws InterruptedException {
		// To launch the chrome browser
		WebDriver driver = new ChromeDriver();
		// To load the google app
		Navigation nav = driver.navigate();
		nav.to("https://www.google.com");
		Thread.sleep(3000);
		// To click on the Gmail link
		driver.findElement(By.linkText("Gmail")).click();
		Thread.sleep(3000);
		// To Move back a single "item" in the browser's history.
		nav.back();
		Thread.sleep(3000);
		// To Move a single "item" forward in the browser's history.
		nav.forward();
		Thread.sleep(3000);
		// To refresh the current page
		nav.refresh();
		
	}

}
