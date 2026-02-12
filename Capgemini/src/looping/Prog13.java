package looping;
import java.util.*;
public class Prog13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int balance=10000;
		while(balance>0) {
			 int withdrawal = sc.nextInt();

	            if (withdrawal > balance) {
	                System.out.println("Insufficient balance");
	            } else {
	                balance = balance - withdrawal;
	                System.out.println("Balance left: " + balance);
	            }	
		}

	}

}
