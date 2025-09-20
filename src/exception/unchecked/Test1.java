package exception.unchecked;

public class Test1 {

	public static void main(String[] args) {
		System.out.println("Program execution is started");
		System.out.println("Program execution is in Progress");
		int a = 100;
		try {
		System.out.println(a/0);
		}catch(ArithmeticException ae) {
			System.out.println("Exception is handled");
			System.err.println(ae.getMessage());
		}
		System.out.println("Program execution is completed");

	}

}
