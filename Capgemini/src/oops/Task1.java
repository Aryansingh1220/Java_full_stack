package oops;

public class Task1 {
	static int s;
	int k;
	public static void add() {
		System.out.println(10);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Task1 a1=new Task1();
		Task1 a2=a1;
		Task1 a3=a2;
		Task1 a4=new Task1();
		System.out.println(a1==a2);
		System.out.println(a3==a2);
		System.out.println(a4==a2);
	}

}
