package exception;
import java.util.*;
class OutOfStock extends Exception{
	String msg="hgdffg";
	OutOfStock(String msg){
//		super(msg);
		this.msg=msg;
	}
//	public String getLocalizedMessage(String msg) {
//		return msg;
//	}
}

public class Product {
	static int total=100;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Product quantity: ");
		int n=sc.nextInt();
		try {
			pro(n);
		}
		catch(OutOfStock e) {
			System.out.println(e.getMessage());
		}
		

	}
	static void pro(int n) throws OutOfStock{
		if(n<total) {
			System.out.println("You can buy this product.");
		}
		else {
			throw new OutOfStock("Out of Stock");
		}
	}

}
