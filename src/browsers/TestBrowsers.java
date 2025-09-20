package browsers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestBrowsers {
	WebDriver driver;

	public void chrome() {
		driver = new ChromeDriver();
	}

	public void firefox() {
		driver = new FirefoxDriver();
	}

	public void edge() {
		driver = new EdgeDriver();
	}

	public void app() {
		driver.get("http://www.google.com");
	}

	public static void main(String[] args) {
		TestBrowsers obj;
		obj = new TestBrowsers();
		obj.chrome();
		obj.app();
		obj = new TestBrowsers();
		obj.edge();
		obj.app();
		obj = new TestBrowsers();
		obj.firefox();
		obj.app();
	}

}
