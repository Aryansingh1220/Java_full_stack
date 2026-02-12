package oops;

public class Check {
	static int a=10;
	static {
		System.out.println(a);
		System.out.println("From stb-1");
		
	}
	static {
		System.out.println("From stb-2");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("From main...");

	}

}
