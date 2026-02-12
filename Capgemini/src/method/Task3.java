package method;
import java.util.*;
public class Task3 {
	public static int marks(int a,int b,int c,int d) {
		return a+b+c+d;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		int d=sc.nextInt();
		System.out.println("Total Marks : "+marks(a,b,c,d));

	}

}
