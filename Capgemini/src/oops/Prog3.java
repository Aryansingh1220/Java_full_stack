package oops;

public class Prog3 {
	private int balance ;
	private int deposit;
	public void setbalance1(int balance) {
		this.balance = balance;
	}
	public void setbalance2(int deposit) {
		this.deposit = deposit;
	}
	public int getbalance() {
		return balance - deposit;
	}

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			Prog3 e = new Prog3();
			e.setbalance1(25000);
			e.setbalance2(10000);
			System.out.println("The balance after deposit money : " + e.getbalance());
			
		}

}
