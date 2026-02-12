package inheritance;

public class Student1 extends Person1{
	static String name="Dinga";
	int price=130;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student1 s1=new Student1();
		s1.display();
	}
	void display() {
		System.out.println(name);
		System.out.println(super.name);
		System.out.println(price);
		System.out.println(super.price);
		
	}

}
