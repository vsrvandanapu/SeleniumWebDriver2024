package browsers;

import org.openqa.selenium.firefox.FirefoxDriver;

public class TestFirefox {

	public static void main(String[] args) {
		// To lauch the firfox browser
		FirefoxDriver driver = new FirefoxDriver();
		// To load the google app
		driver.get("https://google.com");

	}

}
