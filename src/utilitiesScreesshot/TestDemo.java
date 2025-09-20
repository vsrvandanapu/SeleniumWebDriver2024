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

public class TestDemo {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		
		WebElement uName = driver.findElement(By.id("username"));
		File user = uName.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(user, new File(".//screenshots//username1.jpg"));
		uName.sendKeys("vasuvvsr");
		user = uName.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(user, new File(".//screenshots//username2.jpg"));
		
	}

}
