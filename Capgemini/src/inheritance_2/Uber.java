package inheritance_2;
import java.util.Scanner;
public class Uber {
	int price=200;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number: ");
		int n=sc.nextInt();
		Uber u;
		if(n==1) {
			u=new Mini();
			Mini m1=(Mini) u;
			System.out.println("Mini type object");
			System.out.println(m1.price);
		}
		else if(n==2) {
			u=new Sedan();
			Sedan s1=(Sedan)u;
			System.out.println("Sedan type object");
			System.out.println(s1.price);
		}
		else if(n==3) {
			u=new Luxury();
			Luxury l1=(Luxury) u;
			System.out.println("Luxury type object");
			System.out.println(l1.price);
		}
		else {
			Uber u1=new Uber();
			System.out.println(u1.price);
		}

	}
}
class Mini extends Uber{
	int price=100;
	
}
class Sedan extends Uber{
	int price=110;
	
}
class Luxury extends Uber{
	int price=120;

}
