package exception.unchecked;

public class Test2 {

	public static void main(String[] args) {
		System.out.println("Program execution is started");
		System.out.println("Program execution is in Progress");
		int arr[] = {10,20,30,40,50};
		try {
			System.out.println(arr[6]);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("Program execution is completed");

	}

}
