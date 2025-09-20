package utilityOR;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TestIOR {

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\A1\\workspace\\SeleniumWebdriver\\src\\utilityOR\\OR.properties");
		Properties prop = new Properties();
		prop.load(fis);
		
		System.out.println("User name ID attribute value is : " + prop.getProperty("uName_ID"));
		System.out.println("Password Name attribute value is : "+ prop.getProperty("pwd_NAME"));
		System.out.println("Login button CSSSelector value is : "+ prop.getProperty("btnLogin_CSS"));
	}

}
