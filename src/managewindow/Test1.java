package managewindow;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;
/*
 
manage() : Gets the Option interface
window() : gets the window interface
getSize() : Get the size of the current window.
maximize() : Maximizes the current window if it is not already maximized
fullscreen() : Fullscreen the current window if it is not already fullscreen
setSize(Dimension targetSize) : Set the size of the current window.
 */
public class Test1 {

	public static void main(String[] args) throws InterruptedException {
		// Launch chrome browser     
		WebDriver driver = new ChromeDriver();
		// Load the facebook app
		driver.get("https://www.facebook.com/");
		// To maximze the window
		Options opt = driver.manage();
		Window wind = opt.window();
		System.out.println("The window size is : " + wind.getSize());
		System.out.println("The window width is : " + wind.getSize().getWidth());
		System.out.println("The window height is : " + wind.getSize().getHeight());
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		Thread.sleep(3000);
		wind.maximize();
		System.out.println("The window size is : " + wind.getSize());
		System.out.println("The window width is : " + wind.getSize().getWidth());
		System.out.println("The window height is : " + wind.getSize().getHeight());
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		Thread.sleep(3000);
		wind.minimize();
		System.out.println("The window size is : " + wind.getSize());
		System.out.println("The window width is : " + wind.getSize().getWidth());
		System.out.println("The window height is : " + wind.getSize().getHeight());
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		Thread.sleep(3000);
		wind.fullscreen();
		System.out.println("The window size is : " + wind.getSize());
		System.out.println("The window width is : " + wind.getSize().getWidth());
		System.out.println("The window height is : " + wind.getSize().getHeight());
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		Thread.sleep(5000);
		wind.setSize(new Dimension(500,300));
	}

}
