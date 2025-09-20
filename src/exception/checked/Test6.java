package exception.checked;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Test6 {

	public static void main(String[] args)  {
		// TODO Auto-generated method stub
		File f = new File("C:\\Users\\A1\\Desktop\\Data.txt");
		Scanner reader = null;
		try {
			reader = new Scanner(f);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		while(reader.hasNextLine()) {
			String line = reader.nextLine();
			System.out.println(line);
			
		}
		reader.close();
		

	}

}
