package oops;

public class Prog8 {
	private int balance;
	private int withdrawal;
	public void setter1(int withdrawal) {
		if(withdrawal > 0) this.withdrawal = withdrawal;
	}
	public void setter2(int balance) {
		if(balance > 15000) this.balance = balance-withdrawal;
	}
	public int getter() {
		return balance;
	}
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			Prog8 e = new Prog8();
			e.setter1(5000);
			e.setter2(20000);
			System.out.println("Balance after withdrawal: " + e.getter());
		}


}
