package method;
import java.util.*;
public class task1 {
	public static String display() {
		return "Welcome sir, have a great day";
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str="Login";
		String user=sc.nextLine();
		if (user.equals("Login")) {
            System.out.println(display());
        } 
		else {
            System.out.println("Invalid input");
        }
		

	}

}
