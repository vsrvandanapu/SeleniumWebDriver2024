package handlingCalenders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		driver.switchTo().frame(0);
		Thread.sleep(3000);
		// To enter the date in Datefield as "07/08/2024"
		WebElement dateField = driver.findElement(By.xpath("//input[@id='datepicker']"));
		dateField.click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//following::tr/td/a[text()='17']")).click();
		

	}

}
