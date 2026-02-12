package oops;

public class Prog10 {
	private String name;
	private int rollno;
	public void setter1(String name) {
		this.name = name;
	}
	public void setter2(int rollno) {
		this.rollno = rollno;
	}
	public String getter1(){
		return name;
	}
	public int getter2() {
		return rollno;
	}
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			Prog10 e = new Prog10();
			e.setter1("shannu");
			e.setter2(57);
			System.out.println("Name: " + e.getter1());
			System.out.println("Age: " + e.getter2());
		
	}

}
