package filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class Test5Wrting {

	public static void main(String[] args) throws IOException {
		
		FileWriter fw = new FileWriter("C:\\Users\\A1\\Desktop\\Data.txt");
		fw.write("Hello Good Morning");
		fw.close();

	}

}
