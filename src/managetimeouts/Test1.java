package managetimeouts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebDriver.Timeouts;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test1 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		Options opt = driver.manage();
		Window wind = opt.window();
		wind.maximize();
		Timeouts wait = opt.timeouts();
		wait.implicitlyWait(Duration.ofSeconds(10));
//		wait.implicitlyWait(10, TimeUnit.SECONDS);

		driver.get("https://login.yahoo.com/?.src=ym&pspid=1197806870&activity=header-signin&.lang=en-US&.intl=us&.done=https%3A%2F%2Fmail.yahoo.com%2Fd");
		//Enter email id as "swarag_nivas"
		driver.findElement(By.xpath("//input[@id='login-username']")).sendKeys("swarag_nivas");
		// To click on next button
		driver.findElement(By.xpath("//input[@id='login-signin']")).click();
		// To enter the password
		driver.findElement(By.xpath("//input[@id='login-passwd']")).sendKeys("1234");

	}

}
