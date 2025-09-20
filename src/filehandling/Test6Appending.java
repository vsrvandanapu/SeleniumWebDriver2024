package filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class Test6Appending {

	public static void main(String[] args) throws IOException {
		
		FileWriter fw = new FileWriter("C:\\Users\\A1\\Desktop\\Data.txt", true);
		fw.write("\n");
		fw.write("I am learning Java");
		fw.close();

	}

}
