package Operators;

public class task4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  double amount = 2500;
	        boolean premium = true;
	        boolean firstTime = false;
	        boolean discount = (amount > 2000 && premium) || !firstTime;
	        amount -= discount ? amount * 0.10 : 0;
	        System.out.println("Q4 Final Price: " + amount);



	}

}
