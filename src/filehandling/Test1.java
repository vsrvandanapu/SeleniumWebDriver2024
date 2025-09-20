package filehandling;

import java.io.File;

public class Test1 {

	public static void main(String[] args) {
		
		File folderName = new File("C:\\Users\\A1\\Desktop\\Demo");
		if(!folderName.exists())
		{
			folderName.mkdir();
			System.out.println("Folder is Created..");
		}
		else
		{
			System.out.println("Same folder is existed..");
		}

	}

}
