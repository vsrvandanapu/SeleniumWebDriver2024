package exception.unchecked;

public class Test3 {

	public static void main(String[] args) {
		System.out.println("Program execution is started");
		System.out.println("Program execution is in Progress");
		String str=null;
		try {
			System.out.println(str.length());
		} catch (ArithmeticException e) {
			e.printStackTrace();
		}
		catch (Exception ne) {
			//ne.printStackTrace();
			System.out.println("Exception is handled.....");
		}
		System.out.println("Program execution is completed");

	}

}
