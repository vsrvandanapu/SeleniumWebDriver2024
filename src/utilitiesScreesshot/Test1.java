package utilitiesScreesshot;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test1 {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://login.yahoo.com/?.src=ym&pspid=1197806870&activity=header-signin&.lang=en-US&.intl=us&.done=https%3A%2F%2Fmail.yahoo.com%2Fd");
		//Enter email id as "swarag_nivas"
		driver.findElement(By.xpath("//input[@id='login-username']")).sendKeys("swarag_nivas");
		// To click on next button
		driver.findElement(By.xpath("//input[@id='login-signin']")).click();
		Thread.sleep(3000);
		// To enter the password
		driver.findElement(By.xpath("//input[@id='login-passwd']")).sendKeys("1234");
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File srcFile = ts.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(srcFile, new File( "C:\\Users\\A1\\Desktop\\screenshots\\error.png"));

	}

}
