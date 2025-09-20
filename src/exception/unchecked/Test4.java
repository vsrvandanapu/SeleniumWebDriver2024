package exception.unchecked;

public class Test4 {

	public static void main(String[] args) {
		System.out.println("Program execution is started");
		System.out.println("Program execution is in Progress");
		Integer obj = null;
		try {
			obj = new Integer("10xyz");
			System.out.println(obj);
		} catch (ArithmeticException e) {
			e.printStackTrace();
		}
		catch (ArrayIndexOutOfBoundsException ae) {
			ae.printStackTrace();
		}
		catch (Throwable t) {
			t.printStackTrace();
			
		}
		
		System.out.println("Program execution is completed");

	}

}
