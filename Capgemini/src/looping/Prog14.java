package looping;
import java.util.*;
public class Prog14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str="Logout";
		String enter="";
		do {
			System.out.println("Menu");
			enter=sc.nextLine();
			if(enter.equals(str)) {
				System.out.println("Logging out!");
				break;
			}
		}
		while(!enter.equals(str));

	}

}
