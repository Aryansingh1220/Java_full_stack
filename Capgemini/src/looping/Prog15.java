package looping;
import java.util.*;
public class Prog15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int otp=1234;
		int n=3;
		while(n>0) {
			int pin=sc.nextInt();
			if(otp==pin) {
				System.out.println("Login Successfull");
				break;
			}
			else {
				n--;
				System.out.println(n +" Attempts left");
				if(n==0) {
					System.out.println("Login failed account blocked!");
				}
				
			}
		}

	}

}
