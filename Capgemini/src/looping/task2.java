package looping;
import java.util.*;
public class task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		char c;
		do {
			System.out.println("Welcome");
			System.out.println("Enter y to continue:");
			c=sc.next().charAt(0);
		}
		while(c=='y');

	}

}
