package polymorphism;

public class Child extends Parent {
	int a=100;
	static int b=200;
	static int k=299;
	static void demo() {
		System.out.println("From Child demo...");
	}
	void demo1() {
		System.out.println("From child non-static demo...");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child c=new Child();
		c.display();
		int k=399;
		System.out.println(k);
		System.out.println(c.k);

	}
	void display() {
		System.out.println(a);
		System.out.println(super.a);
		System.out.println(b);
		System.out.println(super.b);
		demo();
		super.demo();
		demo1();
		super.demo1();
		
	}

}
