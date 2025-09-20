package actionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestSliders1 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/resources/demos/slider/default.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement sliderElement = driver.findElement(By.cssSelector("div#slider"));
		System.out.println("The slider height and width is :" + sliderElement.getSize());
		System.out.println("The slider height is :" + sliderElement.getSize().height);
		System.out.println("The slider width is :" + sliderElement.getSize().width);

	}
//Exception in thread "main" org.openqa.selenium.InvalidSelectorException: invalid selector
}
