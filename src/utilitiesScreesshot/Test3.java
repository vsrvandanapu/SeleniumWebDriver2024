package utilitiesScreesshot;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test3 {
	public static WebDriver driver;
	public static String filePath;
	public static void waitTo(long seconds) {
		try {
			Thread.sleep(1000 * seconds);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	public static void screenshot() {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File srcFile = ts.getScreenshotAs(OutputType.FILE);
		DateFormat df = new SimpleDateFormat("YYYY_MM_dd_HH_mm_ss");
		filePath = df.format(new Date());
		 
		try {
			FileUtils.copyFile(srcFile, new File("C:\\Users\\A1\\Desktop\\screenshots\\"+filePath+".png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) throws IOException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://login.yahoo.com/?.src=ym&pspid=1197806870&activity=header-signin&.lang=en-US&.intl=us&.done=https%3A%2F%2Fmail.yahoo.com%2Fd");
		Test3.screenshot();
		//Enter email id as "swarag_nivas"
		driver.findElement(By.xpath("//input[@id='login-username']")).sendKeys("swarag_nivas");
		Test3.waitTo(2);
		Test3.screenshot();
		// To click on next button
		driver.findElement(By.xpath("//input[@id='login-signin']")).click();
		Test3.waitTo(2);
		Test3.screenshot();
		// To enter the password
		driver.findElement(By.xpath("//input[@id='login-passwd']")).sendKeys("1234");
		Test3.waitTo(2);
		Test3.screenshot();

	}

}
