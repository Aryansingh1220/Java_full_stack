package Operators;

public class ques2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int people=100;
		int totalBill=10000;
		int gst = 18*totalBill/100;
		int billPerhead=(totalBill-gst)/people;
		System.out.println(gst);
		System.out.println(billPerhead);
		

	}

}
