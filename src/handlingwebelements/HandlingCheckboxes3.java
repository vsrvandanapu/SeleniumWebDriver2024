package handlingwebelements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingCheckboxes3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("http://www.tizag.com/htmlT/htmlcheckboxes.php");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Thread.sleep(3000);
		// To find the total checkboxes in a webpage
		List<WebElement> chkBoxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
		int size =  chkBoxes.size();
		System.out.println("Total checkboxes in a webpage : " + size);
		for(int i = 0; i < size; i++)
		{
//			boolean selectionStatus = chkBoxes.get(i).isSelected();
			if(!(chkBoxes.get(i).isSelected()))
					{
						chkBoxes.get(i).click();
						Thread.sleep(3000);
					}
		}
		
	}

}
