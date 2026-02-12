package method;

import java.util.Scanner;

public class Task5 {
	public static int bill1(int a) {
		return a;
		
	}
	public static int bill2(int a,int b) {
		return a+b;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println(bill1(a));
		System.out.println(bill2(a,b));

	}

}
