package Operators;

public class prog7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int age = 15;
		float ticketprice = 255.00f;
		double discount = 30 * ticketprice / 100;
		double finalprice = ticketprice - discount;
		System.out.println(age > 12 && age < 60  ? "Final ticket price : "+finalprice : "No entry");

	}

}
