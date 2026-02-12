package Operators;

public class task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 double balance = 5000;
	        double withdraw = 1000;
	        boolean active = true;
	        boolean allow = (balance > 0 && active);
	        balance -= allow ? withdraw : 0;
	        System.out.println("Q2 Withdrawal: " + (allow ? "Allowed" : "Denied") + ", Balance: " + balance);


	}

}
