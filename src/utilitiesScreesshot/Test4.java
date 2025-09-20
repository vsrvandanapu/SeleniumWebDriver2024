package utilitiesScreesshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Test4 {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://login.salesforce.com/?locale=in");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement uName = driver.findElement(By.cssSelector("#username"));
		uName.sendKeys("srinivas@cisolutions.com");
		File srcFile1 = uName.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(srcFile1, new File("C:\\Users\\A1\\workspace\\SeleniumWebdriver\\Screenshots\\UserName.png"));
		Thread.sleep(3000);
		File srcFile2 = driver.findElement
				(RelativeLocator.with(By.tagName("input")).above(By.xpath("//input[@id='Login']"))).
				getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(srcFile2, new File("C:\\Users\\A1\\workspace\\SeleniumWebdriver\\Screenshots\\above.png"));
		

	}

}
