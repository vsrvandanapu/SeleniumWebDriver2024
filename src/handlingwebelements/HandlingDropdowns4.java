package handlingwebelements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropdowns4 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/A1/Desktop/dropDownAll.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(3000);
		WebElement phonesDropdown = driver.findElement(By.xpath("//select[@name='Mobdevices']"));
		Select sel = new Select(phonesDropdown);
		// To select the 'Nokia' from MobDevices dropdown with the help of 'selectByVisibleText()'
		sel.selectByVisibleText("Nokia");
		Thread.sleep(3000);
		
		// To select the 'Samsung' from MobDevices dropdown with the help of 'selectByIndex()'
		sel.selectByIndex(2);
		Thread.sleep(3000);
		// To select the 'HTC' from MobDevices dropdown with the help of 'selectByValue()'
		sel.selectByValue("4");
		Thread.sleep(3000);
		/*
		// To deselect the 'Nokia' from MobDevices dropdown with the help of 'deselectByVisibleText()'
		sel.deselectByVisibleText("Nokia");
		Thread.sleep(3000);
		// To deselect the 'Samsung' from MobDevices dropdown with the help of 'deselectByIndex()'
		sel.deselectByIndex(2);
		Thread.sleep(3000);
		// To deselect the 'HTC' from MobDevices dropdown with the help of 'deselectByValue()'
		sel.deselectByValue("4");
		Thread.sleep(3000);*/
		// To deselect all
		sel.deselectAll();
	}

}
