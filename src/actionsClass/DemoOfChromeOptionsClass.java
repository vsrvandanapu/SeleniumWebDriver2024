package actionsClass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DemoOfChromeOptionsClass {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions opt = new ChromeOptions();
//		opt.addArguments("--start-maximized");
		opt.addArguments("--incognito");
		opt.addArguments("--disable-notificatios");
		WebDriver driver = new ChromeDriver(opt);
		driver.get("https://www.spicejet.com/");
//		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);

	}

}
