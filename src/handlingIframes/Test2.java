package handlingIframes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_submit_get");
		Thread.sleep(3000);
		// To switch from home page to frame or iframe with the help of IframeName indexNo
		driver.switchTo().frame(1);
		Thread.sleep(3000);
		// To click on the Try it button
		driver.findElement(By.xpath("//button[text()='Try it']")).click();
		

	}

}
