package utilityOR;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TestConfigurationAndOR {

	public static Properties config = new Properties();
	public static Properties or = new Properties();
	public static FileInputStream fis;
	public static void main(String[] args) {
		
		//C:\Users\A1\workspace\SeleniumWebdriver
		System.out.println("Project Path : " + System.getProperty("user.dir"));
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("Configuration Properties File Reading");
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		try {
			fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\utilityOR\\configuration.properties");
			config.load(fis);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		System.out.println("Browser Name : " + config.getProperty("browser"));
		System.out.println("Applciation Name : " + config.getProperty("appURL"));
		System.out.println("Environment : " + config.getProperty("env"));
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		System.out.println("Object Repository Properties File Reading");
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
		try {
			fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\utilityOR\\OR.properties");
			or.load(fis);
		} catch (IOException e) {
			e.printStackTrace();
		}
		System.out.println("User name ID attribute value is : " + or.getProperty("uName_ID"));
		System.out.println("Password Name attribute value is : "+ or.getProperty("pwd_NAME"));
		System.out.println("Login button CSSSelector value is : "+ or.getProperty("btnLogin_CSS"));
		
		

	}

}
