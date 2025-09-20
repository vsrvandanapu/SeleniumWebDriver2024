package browsers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class TestEdge2 {

	public static void main(String[] args) {
		// To lauch the edge browser
		WebDriver driver = new EdgeDriver();
		// To load the gmail app
		driver.get("https://www.gmail.com");
	}
}
