package Operators;

public class prog3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int age=34;
		int salary=70000;
		int CreditScore=900;
		boolean isEligible=(age>21 && age<60 && salary>=25000 && CreditScore>=700)?true:false;
		System.out.println("Eligible : "+isEligible);

	}

}
