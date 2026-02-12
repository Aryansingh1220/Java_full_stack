package method;
import java.util.*;
public class Task4 {
	public static int  bank(int amount,int deposite) {
		return amount+deposite;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int amount=10000;
		int deposite=sc.nextInt();
		System.out.println("Total amount : "+bank(amount,deposite));
	}

}
