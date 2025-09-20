package actionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TestResizable {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/resources/demos/resizable/default.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		Actions act = new Actions(driver);
		WebElement resize = driver.findElement(By.xpath("//div[@id='resizable']/div[3]"));
		act.dragAndDropBy(resize, 100, 100).build().perform();
		act.pause(Duration.ofSeconds(3)).perform();
		act.dragAndDropBy(resize, 300, 100).build().perform();
		act.pause(Duration.ofSeconds(3)).perform();
		act.dragAndDropBy(resize, 200, 100).build().perform();
		act.pause(Duration.ofSeconds(3)).perform();
		act.dragAndDropBy(resize, -200, -200).build().perform();
	}

}
