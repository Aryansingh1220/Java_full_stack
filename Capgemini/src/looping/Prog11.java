package looping;
import java.util.*;
public class Prog11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str="exit";
		String user=sc.nextLine();
		do {
			System.out.println("Game Khel chup chap");
			user=sc.nextLine();
			
		}
		while(!user.equals(str));
	}

}
