package handlingJavascriptExecutor;

public class TestWidening {
// Implicit Type Casting
	public static void main(String[] args) {
		byte x = 14;
		
		System.out.println(x);
		int y;
		y = (int) 14;
		System.out.println(y);
		char c='a';
		System.out.println(c);
//		int i = c;
		int i = (char)c;
		System.out.println(i);
	}

}
