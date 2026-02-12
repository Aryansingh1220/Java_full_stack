package oops;

public class Prog7 {
	private int emp_id;
	public void setter(int emp_id) {
		this.emp_id = emp_id;
	}
	public int getter() {
		return emp_id;
	}
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			Prog7 e = new Prog7();
			e.setter(1234);
			System.out.println("Empployee id is: " + e.getter());
		}

	}


