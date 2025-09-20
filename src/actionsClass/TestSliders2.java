package actionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TestSliders2 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/resources/demos/slider/default.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement sliderEle = driver.findElement(By.xpath("//div[@id='slider']/span"));
		
		Actions act = new Actions(driver);
		act.dragAndDropBy(sliderEle, 300, 0).build().perform();
//		act.moveToElement(sliderEle, 300, 0).build().perform();
		act.pause(3000).build().perform();
		act.dragAndDropBy(sliderEle, 300, 0).build().perform();
		act.pause(3000).build().perform();
		act.dragAndDropBy(sliderEle, 300, 0).build().perform();
		act.pause(3000).build().perform();
		act.dragAndDropBy(sliderEle, -300, 0).build().perform();
		act.pause(3000).build().perform();
	}

}
