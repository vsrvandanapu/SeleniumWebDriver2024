package webdriver.methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test2 {
//	getCurrentUrl() : Get a string representing the current URL that the browser is looking at.
//  getPageSource() : Get the source of the last loaded page.
	public static void main(String[] args) throws InterruptedException {
		// To launch the chrome browser
		WebDriver driver = new ChromeDriver();
		// To load the gmail application
		driver.get("http://www.gmail.com");
		Thread.sleep(6000);
		String title = driver.getTitle();
		System.out.println("The Page title is : " + title);
		String url = driver.getCurrentUrl();
		System.out.println("The Page url is : " + url);

		

	}

}
