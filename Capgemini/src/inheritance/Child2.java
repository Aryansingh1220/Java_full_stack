package inheritance;

public class Child2 extends Parent2 {
	static {
		System.out.println("Child class is loaded");
	}
	static void test() {
		System.out.println("From child static");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
