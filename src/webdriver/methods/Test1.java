package webdriver.methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test1 {
/*
 
get(String url) : Load a new web page in the current browser window.
close() : Close the current window, quitting the browser if it's the last window currently open.
quit() : Quits this driver, closing every associated window.
getTitle() : Get the title of the current page.
 */
	public static void main(String[] args) throws InterruptedException {
		// To launch the chrome browser
		WebDriver driver = new ChromeDriver();
		// To load the facebook application
		driver.get("http://www.facebook.com");
		Thread.sleep(6000);
//		String expTitle = "Google – log in or sign up";
		String actTitle = driver.getTitle();
		System.out.println("The Page title is : \n" + actTitle);
//		if(actTitle.equals(expTitle))
//		{
//			System.out.println("Test case is passed - Both the titles are equal");
//		}
//		else
//		{
//			System.out.println("Test case is failed - Both the titles are not equal");
//		}
		
		String sourceCode = driver.getPageSource();
		System.out.println("The current Page source code is : \n" + sourceCode);
		// To close the app
		//driver.close();
		driver.quit();

	}

}
