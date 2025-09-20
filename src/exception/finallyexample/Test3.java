package exception.finallyexample;

public class Test3 {
//	Condition 3: Exception occurs and not handled
	public static void main(String[] args) {
		System.out.println("Program execution is started");
		int a = 100;
		try {
			System.out.println(a / 0);
		} catch (NullPointerException ae) {
			System.out.println("Exception is handled");
			System.err.println(ae.getMessage());
		}finally {
			System.out.println("Executed the finally block..");
		}
		System.out.println("Program execution is completed");

	}

}
