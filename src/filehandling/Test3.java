package filehandling;

import java.io.File;
import java.io.IOException;

public class Test3 {

	public static void main(String[] args) throws IOException {
		
		File fileName = new File("C:\\Users\\A1\\Desktop\\Yasaswini.txt");
		if(fileName.exists())
		{
			System.out.println("The same file is already there");
		}
		else
		{
			fileName.createNewFile();
			System.out.println("Note Pad file is Created..");
		}
		
		System.out.println(fileName.getName());

	}

}
