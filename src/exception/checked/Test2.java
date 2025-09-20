package exception.checked;

public class Test2 {

	public static void main(String[] args) {

		System.out.println("Beginging");
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Ending");

	}

}
