package filehandling;

import java.io.File;

public class Test2 {

	public static void main(String[] args) {
		
		File folderName = new File("C:\\Users\\A1\\Desktop\\Demo");
		folderName.delete();
		System.out.println("Folder is deleted..");
	}

}
