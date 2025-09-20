package utilityOR;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestRealTime {

	public static Properties config = new Properties();
	public static Properties or = new Properties();
	public static FileInputStream fis;
	public static WebDriver driver;
	public static void main(String[] args) {
		try {
			fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\utilityOR\\configuration.properties");
			config.load(fis);
		} catch (IOException e) {
			e.printStackTrace();
		}
		if(config.getProperty("browser").equals("chrome")) {
			driver = new ChromeDriver();
		}else if(config.getProperty("browser").equals("ff")) {
			driver = new FirefoxDriver();
		}else if(config.getProperty("browser").equals("edge")) {
			driver = new EdgeDriver();
		}
		driver.get(config.getProperty("appURL"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		try {
			fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\utilityOR\\OR.properties");
			or.load(fis);
		} catch (IOException e) {
			e.printStackTrace();
		}
		driver.findElement(By.id(or.getProperty("uName_ID"))).sendKeys("srinivas@cisolutions.com");
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		driver.findElement(By.name(or.getProperty("pwd_NAME"))).sendKeys("Selenium@1");
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		driver.findElement(By.cssSelector(or.getProperty("btnLogin_CSS"))).click();
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		driver.findElement(By.xpath(or.getProperty("nav_user_XPATH"))).click();
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		driver.findElement(By.xpath(or.getProperty("lnkLogout_XPATH"))).click();
	}

}
