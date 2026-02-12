package oops;

public class Prog9 {
	private String pass;
	public void setter(String pass) {
		if(pass.length() >= 8 && pass != " " ) {
			this.pass = pass;
		}
	}
	public String getter() {
		return pass;
	}
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			Prog9 e = new Prog9();
			e.setter("javafullstack");
			System.out.println("Password is : " + e.getter());
		}

}
