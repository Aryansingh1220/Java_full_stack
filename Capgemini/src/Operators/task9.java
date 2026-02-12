package Operators;

public class task9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  	int units = 350;
	        boolean commercial = false;
	        double rate = (units > 300 || commercial) ? 7.5 : 5.0;
	        double bill = units * rate;
	        bill += bill * 0.10;
	        System.out.println("Bill Amount: " + bill);



	}

}
