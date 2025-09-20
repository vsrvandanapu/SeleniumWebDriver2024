package utilitiesScreesshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.HasFullPageScreenshot;

public class TestFullscreenshotDemo {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new FirefoxDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		Thread.sleep(10000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		
		if(driver instanceof FirefoxDriver) {
			File fullPage = ((HasFullPageScreenshot) driver).getFullPageScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(fullPage, new File(".//screenshots//fullPage.jpg"));
		}else if(driver instanceof ChromeDriver) {
		File visiblePage = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(visiblePage, new File(".//screenshots//visblePage.jpg"));
		
		}
		
//		File visiblePage = driver.getScreenshotAs(OutputType.FILE);
//		FileUtils.copyFile(visiblePage, new File(".//screenshots//full.jpg"));
//		
//		File fullPage = driver.getFullPageScreenshotAs(OutputType.FILE);
//		FileUtils.copyFile(fullPage, new File(".//screenshots//full.jpg"));
		
//		File user = driver.getScreenshotAs(OutputType.FILE);
//		FileUtils.copyFile(user, new File(".//screenshots//username1.jpg"));
//		uName.sendKeys("vasuvvsr");
//		user = uName.getScreenshotAs(OutputType.FILE);
//		FileUtils.copyFile(user, new File(".//screenshots//username2.jpg"));
		
	}

}

