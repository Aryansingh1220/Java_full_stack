package method;
import java.util.*;
public class Task6 {
	public static int bill1(int a) {
		return a;
		
	}
	public static int bill2(int a,int b) {
		return a+b;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int salary=sc.nextInt();
		int bonus=sc.nextInt();
		System.out.println(bill1(salary));
		System.out.println(bill2(salary,bonus));

	}

}
