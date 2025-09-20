package utilityOR;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TestConfiguration {
	
	public static void main(String[] args) throws IOException {
		
		File f = new File("C:\\Users\\A1\\workspace\\SeleniumWebdriver\\src\\utilityOR\\configuration.properties");
		FileInputStream fis = new FileInputStream(f);
		Properties prop = new Properties();
		prop.load(fis);
		
		System.out.println("Browser Name : " + prop.getProperty("browser"));
		System.out.println("Applciation Name : " + prop.getProperty("appURL"));
		System.out.println("Environment : " + prop.getProperty("env"));
	}

}
