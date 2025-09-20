package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestPartialLinkText {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://parabank.parasoft.com/parabank/index.htm");
		Thread.sleep(4000);
		// To click on the Forgot login info? link
		driver.findElement(By.partialLinkText("info?")).click();
//		driver.findElement(By.partialLinkText("login")).click();
//		driver.findElement(By.partialLinkText("Forgot")).click();
	}

}
