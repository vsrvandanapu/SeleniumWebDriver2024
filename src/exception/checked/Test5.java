package exception.checked;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Test5 {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		File f = new File("C:\\Users\\A1\\Desktop\\Data.txt");
		Scanner reader = new Scanner(f);
		while(reader.hasNextLine()) {
			String line = reader.nextLine();
			System.out.println(line);
			
		}
		reader.close();
		

	}

}
