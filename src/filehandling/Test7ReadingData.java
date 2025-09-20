package filehandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Test7ReadingData {
	
	public static void main(String[] args) throws IOException {
		
		FileReader fr = new FileReader("C:\\Users\\A1\\Desktop\\Data.txt");
		BufferedReader br = new BufferedReader(fr);
		String line;
		while((line = br.readLine() )!= null)
		{
			System.out.println(line);
		}
		br.close();
		fr.close();
	}

}
