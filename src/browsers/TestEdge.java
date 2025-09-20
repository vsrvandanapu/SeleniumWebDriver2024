package browsers;

import org.openqa.selenium.edge.EdgeDriver;

public class TestEdge {

	public static void main(String[] args) {
		// To lauch the edge browser
		EdgeDriver driver = new EdgeDriver();
		// To load the gmail app
		driver.get("https://gmail.com");
	}

}
