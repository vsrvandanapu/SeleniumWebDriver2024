package handlingJavascriptExecutor;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_submit_get");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		// To switch from home page to iframe
		driver.switchTo().frame("iframeResult");
		Thread.sleep(3000);
		// how to highlight an element(Submit the form) using java script
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("document.getElementById('mySubmit').style.color='red'");
		Thread.sleep(3000);
		// To click on the Try it button with the help of JavascriptExecutor interface
		js.executeScript("myFunction();");
	}

}
