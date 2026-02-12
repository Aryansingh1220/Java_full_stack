package oops;

public class Test {
	static int a=10;
	static int b;
	static {
		System.out.println("From sib-1..");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("From sib-1..");

	}
	public static void demo() {
		System.out.println("From sib-1..");
	}
	static {
		System.out.println(a);
	}

}
