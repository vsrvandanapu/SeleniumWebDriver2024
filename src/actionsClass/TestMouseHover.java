package actionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class TestMouseHover {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-notificatios");
		WebDriver driver = new ChromeDriver(opt);
		driver.get("https://www.spicejet.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		
		Actions act = new Actions(driver);
		// Mousehover action on SpiceClub
		WebElement spiceClub = driver.findElement(By.xpath("//div[text()='SpiceClub']"));
		act.moveToElement(spiceClub).build().perform();
		Thread.sleep(3000);
		// Normal click on OurProgram
		driver.findElement(By.xpath("//div[text()='Our Program']")).click();
	
			
	}

}
