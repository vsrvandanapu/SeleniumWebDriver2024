package utilitiesScreesshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test5 {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		if(driver instanceof FirefoxDriver) {
			File fullPage = ((FirefoxDriver)driver).getFullPageScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(fullPage, new File( "C:\\Users\\A1\\workspace\\SeleniumWebdriver\\Screenshots\\FullPageFFAmazon.png"));
		}else if(driver instanceof ChromeDriver) {
			File visiblePage = ((RemoteWebDriver)driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(visiblePage, new File( "C:\\Users\\A1\\workspace\\SeleniumWebdriver\\Screenshots\\VisiblePageFFAmazon.png"));
		}
//		TakesScreenshot ts = (TakesScreenshot) driver;
//		File srcFile = ts.getScreenshotAs(OutputType.FILE);
//		

	}

}
