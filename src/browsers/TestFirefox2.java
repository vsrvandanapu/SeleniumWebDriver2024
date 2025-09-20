package browsers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestFirefox2 {

	public static void main(String[] args) {
		// To lauch the firfox browser
		WebDriver driver = new FirefoxDriver();
		// To load the google app
		driver.get("https://www.google.com");
		

	}
/*
 xception in thread "main" org.openqa.selenium.InvalidArgumentException:
  Malformed URL: URL constructor: www.google.com is not a valid URL.
 */
}
