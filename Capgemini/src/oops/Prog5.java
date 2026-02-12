package oops;

public class Prog5 {
	private int booksavailable;
	//setter
	public void setter(int booksavailable) {
		this.booksavailable = booksavailable;
	}
	//getter
	public int getter() {
		return booksavailable;
	}
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			Prog5 e = new Prog5();
			e.setter(45);
			System.out.println("Books available in library: " + e.getter());
			
		}


}
