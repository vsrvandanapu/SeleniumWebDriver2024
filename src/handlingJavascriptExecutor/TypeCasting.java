package handlingJavascriptExecutor;

public class TypeCasting {

	public static void main(String[] args) {
		
		Parent p = (Parent) new Child();
		Child c = (Child) p;
		c.show();
		c.display();
//		p.print();
		
//		Child c = (Child) new Parent();
//		c.show();
//		c.display();
//		c.print();

	}

}
