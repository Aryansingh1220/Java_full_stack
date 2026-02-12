package oops;

public class Prog6 {
	private int age ;
	//setter
	public void setter(int age) {
		if(age>5 && age<25) this.age = age;
	}
	//getter
	public int getter() {
		return age;
	}
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			Prog6 e = new Prog6();
			e.setter(24);
			System.out.println("Student age: " + e.getter());
			
		}

	}
