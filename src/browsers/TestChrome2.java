package browsers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestChrome2 {

	public static void main(String[] args) {
		// Organize the Imports : Ctrl + Shift + O
		/*
		 To create an Object : InterfaceName refVar = new ClassName();
		 */

		// To lauch the chrome browser
		WebDriver driver = new ChromeDriver();
		// To load the facebook app
		driver.get("http://www.facebook.com");
		
	}

}
