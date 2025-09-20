package browsers;

import org.openqa.selenium.chrome.ChromeDriver;

public class TestChrome {

	public static void main(String[] args) {
		
		/*
		 To create an Object : ClassName refVar = new ClassName();
		 */

		// To lauch the chrome browser
		ChromeDriver driver = new ChromeDriver();
		// To load the facebook app
		driver.get("http://www.facebook.com");		
		
	}

}
