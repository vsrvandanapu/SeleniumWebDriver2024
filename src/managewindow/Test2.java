package managewindow;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test2 {

	public static void main(String[] args) {
		// Launch chrome browser
		WebDriver driver = new ChromeDriver();
		driver.get("https://login.yahoo.com/?.src=ym&pspid=159600001&activity=mail-direct&.lang=en-US&.intl=us&.done=https%3A%2F%2Fmail.yahoo.com%2Fd%2F");
		driver.findElement(By.cssSelector("#login-username")).sendKeys("swarag_nivas");
		driver.findElement(By.cssSelector("#login-signin")).click();
		driver.findElement(By.cssSelector("#login-passwd")).sendKeys("swarag_nivas");
		
		

	}

}
