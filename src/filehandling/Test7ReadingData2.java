package filehandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Test7ReadingData2 {
	
	public static void main(String[] args) throws IOException {
		
		FileReader fr = new FileReader("C:\\Users\\A1\\Desktop\\Data.txt");
		BufferedReader br = new BufferedReader(fr);
		System.out.println((char)br.read()); 
		System.out.println((char)br.read()); 
		br.close();
		fr.close();
	}

}
