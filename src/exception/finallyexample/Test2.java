package exception.finallyexample;

public class Test2 {
//Condition 2: Exception occurs and handled
	public static void main(String[] args) {
		System.out.println("Program execution is started");
		int a = 100;
		try {
			System.out.println(a / 0);
		} catch (ArithmeticException ae) {
			System.out.println("Exception is handled");
		}finally {
			System.out.println("Executed the finally block..");
		}
		System.out.println("Program execution is completed");

	}

}
